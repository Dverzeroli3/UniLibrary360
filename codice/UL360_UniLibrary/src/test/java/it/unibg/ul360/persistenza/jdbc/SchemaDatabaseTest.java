package it.unibg.ul360.persistenza.jdbc;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Verifica di schema.sql, dati_esempio.sql e dei trigger H2 (issue #20) su un
 * database in memoria. Ogni test lavora in una transazione annullata alla fine.
 *
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
class SchemaDatabaseTest {

    private static GestoreDatabase db;
    private Connection conn;

    @BeforeAll
    static void creaDatabase() throws SQLException {
        System.setProperty(GestoreDatabase.PROPRIETA_URL, "jdbc:h2:mem:ul360test;DB_CLOSE_DELAY=-1");
        db = GestoreDatabase.getIstanza();
        db.inizializzaSchema();
    }

    @BeforeEach
    void apriTransazione() throws SQLException {
        conn = db.getConnessione();
        conn.setAutoCommit(false);
    }

    @AfterEach
    void annullaTransazione() throws SQLException {
        conn.rollback();
        conn.setAutoCommit(true);
    }

    // ------------------------------------------------------------ utilità ---

    private long numero(String sql) throws SQLException {
        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            rs.next();
            return rs.getLong(1);
        }
    }

    private void esegui(String sql) throws SQLException {
        try (Statement st = conn.createStatement()) {
            st.executeUpdate(sql);
        }
    }

    private void assertRifiutato(String sql) {
        assertThrows(SQLException.class, () -> esegui(sql));
    }

    private void assertRifiutatoDaTrigger(String sql) {
        SQLException e = assertThrows(SQLException.class, () -> esegui(sql));
        assertTrue(e.getMessage().contains("storico") || e.getMessage().contains("prestito aperto")
                || e.getMessage().contains("non si modifica"), e.getMessage());
    }

    private static final String ID_PRESTITO_INV = "(SELECT P.ID FROM PRESTITO P JOIN COPIA C ON C.ID = P.COPIA_ID "
            + "WHERE C.NUMERO_INVENTARIO = '%s')";

    // ------------------------------------------------- schema e dati ---

    @Test
    void schemaIdempotenteEDatiCaricatiUnaVolta() throws SQLException {
        db.inizializzaSchema();
        assertEquals(7, numero("SELECT COUNT(*) FROM UTENTE"));
        assertEquals(8, numero("SELECT COUNT(*) FROM VOLUME"));
        assertEquals(16, numero("SELECT COUNT(*) FROM COPIA"));
        assertEquals(5, numero("SELECT COUNT(*) FROM PRESTITO"));
        assertEquals(2, numero("SELECT COUNT(*) FROM SANZIONE"));
        assertEquals(5, numero("SELECT COUNT(*) FROM PRENOTAZIONE"));
    }

    @Test
    void datiEsempioCopronoTuttiGliStati() throws SQLException {
        assertEquals(3, numero("SELECT COUNT(DISTINCT TIPO) FROM UTENTE"));
        assertEquals(6, numero("SELECT COUNT(DISTINCT STATO) FROM COPIA"));
        assertEquals(3, numero("SELECT COUNT(DISTINCT STATO) FROM PRESTITO"));
        assertEquals(5, numero("SELECT COUNT(DISTINCT STATO) FROM PRENOTAZIONE"));
        assertEquals(2, numero("SELECT COUNT(DISTINCT TIPO) FROM SANZIONE"));
        assertEquals(2, numero("SELECT COUNT(DISTINCT STATO) FROM SANZIONE"));
    }

    @Test
    void datiEsempioCoerentiConLeMacchineAStati() throws SQLException {
        // ogni copia IN_PRESTITO ha esattamente un prestito aperto, e viceversa
        assertEquals(0, numero("SELECT COUNT(*) FROM COPIA C WHERE C.STATO = 'IN_PRESTITO' AND "
                + "(SELECT COUNT(*) FROM PRESTITO P WHERE P.COPIA_ID = C.ID AND P.STATO <> 'CHIUSO') <> 1"));
        assertEquals(0, numero("SELECT COUNT(*) FROM PRESTITO P JOIN COPIA C ON C.ID = P.COPIA_ID "
                + "WHERE P.STATO <> 'CHIUSO' AND C.STATO <> 'IN_PRESTITO'"));
        // ogni copia ASSEGNATA ha una prenotazione COPIA_ASSEGNATA
        assertEquals(0, numero("SELECT COUNT(*) FROM COPIA C WHERE C.STATO = 'ASSEGNATA' AND NOT EXISTS "
                + "(SELECT 1 FROM PRENOTAZIONE R WHERE R.COPIA_ID = C.ID AND R.STATO = 'COPIA_ASSEGNATA')"));
        // un prestito in corso non e' scaduto, uno scaduto si'
        assertEquals(0, numero("SELECT COUNT(*) FROM PRESTITO WHERE STATO = 'IN_CORSO' AND DATA_SCADENZA < CURRENT_DATE"));
        assertEquals(0, numero("SELECT COUNT(*) FROM PRESTITO WHERE STATO = 'SCADUTO' AND DATA_SCADENZA >= CURRENT_DATE"));
        // PRN.1: chi e' in coda aspetta un volume senza copie disponibili
        assertEquals(0, numero("SELECT COUNT(*) FROM PRENOTAZIONE R WHERE R.STATO = 'IN_CODA' AND EXISTS "
                + "(SELECT 1 FROM COPIA C WHERE C.VOLUME_ID = R.VOLUME_ID AND C.STATO = 'DISPONIBILE')"));
    }

    @Test
    void identificativoGeneratoPerOgniTipo() throws SQLException {
        assertEquals(1, numero("SELECT COUNT(*) FROM UTENTE WHERE IDENTIFICATIVO = 'B001' AND TIPO = 'BIBLIOTECARIO'"));
        assertEquals(1, numero("SELECT COUNT(*) FROM UTENTE WHERE IDENTIFICATIVO = '1065001' AND TIPO = 'STUDENTE'"));
        assertEquals(1, numero("SELECT COUNT(*) FROM UTENTE WHERE IDENTIFICATIVO = 'D0101' AND TIPO = 'DOCENTE'"));
    }

    @Test
    void importoLettoComeBigDecimal() throws SQLException {
        try (Statement st = conn.createStatement();
                ResultSet rs = st.executeQuery("SELECT IMPORTO FROM SANZIONE WHERE TIPO = 'RITARDO'")) {
            rs.next();
            assertEquals(new BigDecimal("2.00"), rs.getBigDecimal(1));
        }
    }

    // ------------------------------------------------- vincoli ---

    @Test
    void emailEIdentificativoUnivoci() {
        assertRifiutato("INSERT INTO UTENTE (TIPO, NOME, COGNOME, EMAIL, PASSWORD_HASH, MATRICOLA) "
                + "VALUES ('STUDENTE', 'X', 'Y', 'luca.bianchi@ul360.example', 'h', '1069999')");
        // un codice docente uguale a una matricola esistente
        assertRifiutato("INSERT INTO UTENTE (TIPO, NOME, COGNOME, EMAIL, PASSWORD_HASH, CODICE_DOCENTE) "
                + "VALUES ('DOCENTE', 'X', 'Y', 'nuovo@ul360.example', 'h', '1065001')");
    }

    @Test
    void colonneCoerentiConIlTipo() {
        assertRifiutato("INSERT INTO UTENTE (TIPO, NOME, COGNOME, EMAIL, PASSWORD_HASH) "
                + "VALUES ('STUDENTE', 'X', 'Y', 'a@ul360.example', 'h')");
        assertRifiutato("INSERT INTO UTENTE (TIPO, NOME, COGNOME, EMAIL, PASSWORD_HASH, MATRICOLA, CODICE_DOCENTE) "
                + "VALUES ('STUDENTE', 'X', 'Y', 'b@ul360.example', 'h', '1069998', 'D9999')");
        assertRifiutato("INSERT INTO UTENTE (TIPO, NOME, COGNOME, EMAIL, PASSWORD_HASH, CODICE_OPERATORE) "
                + "VALUES ('ADMIN', 'X', 'Y', 'c@ul360.example', 'h', 'B999')");
    }

    @Test
    void statiFuoriDallEnumRifiutati() {
        assertRifiutato("UPDATE COPIA SET STATO = 'PERSA' WHERE NUMERO_INVENTARIO = 'INV-0006'");
        assertRifiutato("UPDATE PRENOTAZIONE SET STATO = 'SCONOSCIUTO' WHERE STATO = 'IN_CODA'");
    }

    @Test
    void isbnEInventarioUnivoci() {
        assertRifiutato("INSERT INTO VOLUME (ISBN, TITOLO, AUTORI, ANNO_PUBBLICAZIONE) "
                + "VALUES ('9780134685991', 'Doppione', 'X', 2020)");
        assertRifiutato("INSERT INTO COPIA (VOLUME_ID, NUMERO_INVENTARIO, COLLOCAZIONE) "
                + "SELECT ID, 'INV-0001', 'X' FROM VOLUME WHERE ISBN = '9780134685991'");
    }

    @Test
    void piuVolumiSenzaIsbnAmmessi() {
        assertDoesNotThrow(() -> esegui("INSERT INTO VOLUME (TITOLO, AUTORI, ANNO_PUBBLICAZIONE) "
                + "VALUES ('Appunti', 'X', 2026)"));
    }

    @Test
    void prestitoChiusoHaDataRestituzione() {
        assertRifiutato("UPDATE PRESTITO SET STATO = 'CHIUSO' WHERE ID = " + String.format(ID_PRESTITO_INV, "INV-0004"));
    }

    @Test
    void unaSanzionePerTipoPerPrestito() {
        assertRifiutato("INSERT INTO SANZIONE (UTENTE_ID, PRESTITO_ID, TIPO, IMPORTO, DATA_EMISSIONE) "
                + "SELECT UTENTE_ID, PRESTITO_ID, TIPO, 1.00, CURRENT_DATE FROM SANZIONE WHERE TIPO = 'RITARDO'");
    }

    @Test
    void sanzioneDellUtenteDelPrestito() {
        // prestito di Luca, sanzione intestata a Marco
        assertRifiutato("INSERT INTO SANZIONE (UTENTE_ID, PRESTITO_ID, TIPO, IMPORTO, DATA_EMISSIONE) "
                + "SELECT (SELECT ID FROM UTENTE WHERE IDENTIFICATIVO = '1065002'), "
                + String.format(ID_PRESTITO_INV, "INV-0004") + ", 'RITARDO', 1.00, CURRENT_DATE");
    }

    @Test
    void importoPositivo() {
        assertRifiutato("UPDATE SANZIONE SET IMPORTO = 0 WHERE STATO = 'DA_PAGARE'");
    }

    @Test
    void volumeSenzaStoricoSiRimuoveConLeCopie() throws SQLException {
        esegui("DELETE FROM VOLUME WHERE TITOLO = 'Dispense di Ingegneria del Software'");
        assertEquals(14, numero("SELECT COUNT(*) FROM COPIA"));
    }

    @Test
    void volumeConStoricoNonSiCancella() {
        assertRifiutato("DELETE FROM VOLUME WHERE ISBN = '9780133943030'");
    }

    // ------------------------------------------------- trigger ---

    @Test
    void secondoPrestitoApertoSullaStessaCopiaRifiutato() {
        assertRifiutatoDaTrigger("INSERT INTO PRESTITO (UTENTE_ID, COPIA_ID, DATA_INIZIO, DATA_SCADENZA) "
                + "SELECT (SELECT ID FROM UTENTE WHERE IDENTIFICATIVO = 'D0102'), ID, CURRENT_DATE, "
                + "DATEADD('DAY', 60, CURRENT_DATE) FROM COPIA WHERE NUMERO_INVENTARIO = 'INV-0004'");
    }

    @Test
    void prestitoChiusoSuCopiaGiaPrestataAmmesso() {
        assertDoesNotThrow(() -> esegui("INSERT INTO PRESTITO (UTENTE_ID, COPIA_ID, DATA_INIZIO, DATA_SCADENZA, "
                + "DATA_RESTITUZIONE, STATO) SELECT (SELECT ID FROM UTENTE WHERE IDENTIFICATIVO = 'D0102'), ID, "
                + "DATEADD('DAY', -300, CURRENT_DATE), DATEADD('DAY', -240, CURRENT_DATE), "
                + "DATEADD('DAY', -250, CURRENT_DATE), 'CHIUSO' FROM COPIA WHERE NUMERO_INVENTARIO = 'INV-0004'"));
    }

    @Test
    void aggiornamentiNormaliDelPrestitoAmmessi() {
        String id = String.format(ID_PRESTITO_INV, "INV-0004");
        assertDoesNotThrow(() -> esegui("UPDATE PRESTITO SET NUMERO_RINNOVI = 1, "
                + "DATA_SCADENZA = DATEADD('DAY', 30, DATA_SCADENZA) WHERE ID = " + id));
        assertDoesNotThrow(() -> esegui("UPDATE PRESTITO SET STATO = 'CHIUSO', DATA_RESTITUZIONE = CURRENT_DATE "
                + "WHERE ID = " + id));
    }

    @Test
    void prestitoChiusoNonSiModificaNeSiCancella() {
        String id = String.format(ID_PRESTITO_INV, "INV-0001");
        assertRifiutatoDaTrigger("UPDATE PRESTITO SET DATA_RESTITUZIONE = CURRENT_DATE WHERE ID = " + id);
        assertRifiutatoDaTrigger("DELETE FROM PRESTITO WHERE ID = " + id);
        assertRifiutatoDaTrigger("DELETE FROM PRESTITO WHERE ID = " + String.format(ID_PRESTITO_INV, "INV-0004"));
    }

    @Test
    void pagamentoAmmessoPoiSanzioneBloccata() {
        assertDoesNotThrow(() -> esegui("UPDATE SANZIONE SET STATO = 'PAGATA', DATA_PAGAMENTO = CURRENT_DATE "
                + "WHERE TIPO = 'DANNEGGIAMENTO'"));
        assertRifiutatoDaTrigger("UPDATE SANZIONE SET IMPORTO = 1.00 WHERE TIPO = 'DANNEGGIAMENTO'");
        assertRifiutatoDaTrigger("DELETE FROM SANZIONE WHERE TIPO = 'RITARDO'");
    }
}
