package unibg.ul360.config;

import java.util.*;

/**
 * Parametri PER.1-PER.12 (Doc. 3, sezione 3).
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class Configurazione {

    /**
     * Default constructor
     */
    public Configurazione() {
    }

    /**
     * 
     */
    private Properties proprieta;

    /**
     * Legge il file ul360.properties (percorso relativo, nessun percorso assoluto)
     * @param percorso 
     * @return
     */
    public static Configurazione carica(String percorso) {
        // TODO implement here
        return null;
    }

    /**
     * @param chiave 
     * @return
     */
    public int getIntero(String chiave) {
        // TODO implement here
        return 0;
    }

    /**
     * @param chiave 
     * @return
     */
    public BigDecimal getImporto(String chiave) {
        // TODO implement here
        return null;
    }

}