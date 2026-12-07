package it.unibg.ul360.persistenza.jdbc;

import java.sql.Connection;

/**
 * Singleton: unica connessione al database embedded H2.
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class GestoreDatabase {

    private static GestoreDatabase istanza;

    /** jdbc:h2:./data/ul360 */
    private String url;

    /** Singleton: costruttore privato. */
    private GestoreDatabase() {
    }

    /** Singleton */
    public static GestoreDatabase getIstanza() {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    public Connection getConnessione() {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    /** Crea le tabelle se non esistono (FUN.4) */
    public void inizializzaSchema() {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    public void chiudi() {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }
}
