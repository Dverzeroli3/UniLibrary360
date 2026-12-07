package it.unibg.ul360.config;

import java.math.BigDecimal;
import java.util.Properties;

/**
 * Parametri PER.1-PER.12 (Doc. 3, sezione 3).
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class Configurazione {

    private Properties proprieta;

    /** Legge il file ul360.properties (percorso relativo, nessun percorso assoluto) */
    public static Configurazione carica(String percorso) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    public int getIntero(String chiave) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    public BigDecimal getImporto(String chiave) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }
}

//TEST CONNESSIONE GITHUB