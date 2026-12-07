package unibg.ul360.persistenza.jdbc;

import java.util.*;

/**
 * Singleton: unica connessione al database embedded H2.
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class GestoreDatabase {

    /**
     * Default constructor
     */
    public GestoreDatabase() {
    }

    /**
     * 
     */
    private static GestoreDatabase istanza;

    /**
     * jdbc:h2:./data/ul360
     */
    private String url;

    /**
     * Singleton
     * @return
     */
    public static GestoreDatabase getIstanza() {
        // TODO implement here
        return null;
    }

    /**
     * @return
     */
    public Connection getConnessione() {
        // TODO implement here
        return null;
    }

    /**
     * Crea le tabelle se non esistono (FUN.4)
     */
    public void inizializzaSchema() {
        // TODO implement here
    }

    /**
     * 
     */
    public void chiudi() {
        // TODO implement here
    }

}