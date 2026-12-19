package it.unibg.ul360.persistenza.jdbc;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.h2.tools.RunScript;

/**
 * Singleton: unica connessione al database H2. URL sostituibile con {@value #PROPRIETA_URL}.
 * La connessione non va chiusa dai repository.
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class GestoreDatabase {

    public static final String PROPRIETA_URL = "ul360.db.url";
    /** "false" = niente dati di esempio */
    public static final String PROPRIETA_DATI_ESEMPIO = "ul360.db.datiEsempio";

    private static final String URL_PREDEFINITO = "jdbc:h2:./data/ul360";
    private static final String SCRIPT_SCHEMA = "/db/schema.sql";
    private static final String SCRIPT_DATI_ESEMPIO = "/db/dati_esempio.sql";
    private static final Logger LOG = LogManager.getLogger(GestoreDatabase.class);

    private static GestoreDatabase istanza;

    private final String url;

    private Connection connessione;

    private GestoreDatabase() {
        url = System.getProperty(PROPRIETA_URL, URL_PREDEFINITO);
    }

    public static synchronized GestoreDatabase getIstanza() {
        if (istanza == null) {
            istanza = new GestoreDatabase();
        }
        return istanza;
    }

    public synchronized Connection getConnessione() throws SQLException {
        if (connessione == null || connessione.isClosed()) {
            connessione = DriverManager.getConnection(url, "sa", "");
            LOG.info("Connessione aperta a {}", url);
        }
        return connessione;
    }

    /** FUN.4: crea lo schema; dati di esempio solo se non ci sono utenti. */
    public void inizializzaSchema() throws SQLException {
        Connection conn = getConnessione();
        eseguiScript(conn, SCRIPT_SCHEMA);
        boolean datiEsempio = !"false".equalsIgnoreCase(System.getProperty(PROPRIETA_DATI_ESEMPIO));
        if (datiEsempio && contaUtenti(conn) == 0) {
            eseguiScript(conn, SCRIPT_DATI_ESEMPIO);
            LOG.info("Database vuoto: caricati i dati di esempio");
        }
    }

    public synchronized void chiudi() {
        if (connessione != null) {
            try {
                connessione.close();
            } catch (SQLException e) {
                LOG.warn("Errore nella chiusura del database", e);
            }
            connessione = null;
        }
    }

    private static long contaUtenti(Connection conn) throws SQLException {
        try (Statement st = conn.createStatement();
                ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM UTENTE")) {
            rs.next();
            return rs.getLong(1);
        }
    }

    private static void eseguiScript(Connection conn, String risorsa) throws SQLException {
        try (InputStream in = GestoreDatabase.class.getResourceAsStream(risorsa)) {
            if (in == null) {
                throw new SQLException("Script non trovato nel classpath: " + risorsa);
            }
            try (Reader reader = new InputStreamReader(in, StandardCharsets.UTF_8)) {
                RunScript.execute(conn, reader);
            }
        } catch (IOException e) {
            throw new SQLException("Errore nella lettura di " + risorsa, e);
        }
        LOG.debug("Eseguito {}", risorsa);
    }
}
