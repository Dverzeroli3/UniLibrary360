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
 * Singleton: unica connessione al database embedded H2.
 * <p>
 * L'URL predefinito è {@code jdbc:h2:./data/ul360} (percorso relativo alla
 * cartella di avvio). I test possono usare un database in memoria impostando,
 * prima della prima chiamata a {@link #getIstanza()}, la proprietà di sistema
 * {@value #PROPRIETA_URL}, per esempio
 * {@code jdbc:h2:mem:test;DB_CLOSE_DELAY=-1}.
 * <p>
 * I repository JDBC non devono chiudere la connessione restituita da
 * {@link #getConnessione()}: chiudono solo i loro Statement e ResultSet.
 *
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class GestoreDatabase {

    /** Proprietà di sistema che sostituisce l'URL predefinito. */
    public static final String PROPRIETA_URL = "ul360.db.url";
    /** Proprietà di sistema: "false" per non caricare i dati di esempio. */
    public static final String PROPRIETA_DATI_ESEMPIO = "ul360.db.datiEsempio";

    private static final String URL_PREDEFINITO = "jdbc:h2:./data/ul360";
    private static final String SCRIPT_SCHEMA = "/db/schema.sql";
    private static final String SCRIPT_DATI_ESEMPIO = "/db/dati_esempio.sql";
    private static final Logger LOG = LogManager.getLogger(GestoreDatabase.class);

    private static GestoreDatabase istanza;

    /** jdbc:h2:./data/ul360 */
    private final String url;

    private Connection connessione;

    /** Singleton: costruttore privato. */
    private GestoreDatabase() {
        url = System.getProperty(PROPRIETA_URL, URL_PREDEFINITO);
    }

    /** Singleton */
    public static synchronized GestoreDatabase getIstanza() {
        if (istanza == null) {
            istanza = new GestoreDatabase();
        }
        return istanza;
    }

    /** Restituisce la connessione, aprendola se necessario. */
    public synchronized Connection getConnessione() throws SQLException {
        if (connessione == null || connessione.isClosed()) {
            connessione = DriverManager.getConnection(url, "sa", "");
            LOG.info("Connessione aperta a {}", url);
        }
        return connessione;
    }

    /**
     * Crea le tabelle se non esistono (FUN.4) eseguendo {@code db/schema.sql}.
     * Al primo avvio, se non c'è nessun utente, carica anche
     * {@code db/dati_esempio.sql}: senza un bibliotecario nessuno potrebbe
     * accedere, perché non c'è un caso d'uso per crearne uno.
     */
    public void inizializzaSchema() throws SQLException {
        Connection conn = getConnessione();
        eseguiScript(conn, SCRIPT_SCHEMA);
        boolean datiEsempio = !"false".equalsIgnoreCase(System.getProperty(PROPRIETA_DATI_ESEMPIO));
        if (datiEsempio && contaUtenti(conn) == 0) {
            eseguiScript(conn, SCRIPT_DATI_ESEMPIO);
            LOG.info("Database vuoto: caricati i dati di esempio");
        }
    }

    /** Chiude la connessione (alla chiusura dell'applicazione). */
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
