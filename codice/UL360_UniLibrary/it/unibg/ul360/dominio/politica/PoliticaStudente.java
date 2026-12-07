package unibg.ul360.dominio.politica;

import java.util.*;

/**
 * Valori PER per gli studenti, letti da Configurazione.
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class PoliticaStudente implements PoliticaPrestito {

    /**
     * Default constructor
     */
    public PoliticaStudente() {
    }

    /**
     * 
     */
    private Configurazione config;

    /**
     * PER.1
     * @return
     */
    public int getMaxPrestiti() {
        // TODO implement here
        return 0;
    }

    /**
     * PER.3
     * @return
     */
    public int getMaxRinnovi() {
        // TODO implement here
        return 0;
    }

    /**
     * PER.5
     * @return
     */
    public int getMaxPrenotazioni() {
        // TODO implement here
        return 0;
    }

    /**
     * PER.2
     * @param dataInizio 
     * @return
     */
    public LocalDate calcolaScadenzaPrestito(LocalDate dataInizio) {
        // TODO implement here
        return null;
    }

    /**
     * PER.4
     * @param scadenzaAttuale 
     * @return
     */
    public LocalDate calcolaScadenzaRinnovo(LocalDate scadenzaAttuale) {
        // TODO implement here
        return null;
    }

    /**
     * PER.1
     * @return
     */
    public abstract int getMaxPrestiti();

    /**
     * PER.3
     * @return
     */
    public abstract int getMaxRinnovi();

    /**
     * PER.5
     * @return
     */
    public abstract int getMaxPrenotazioni();

    /**
     * PER.2
     * @param dataInizio 
     * @return
     */
    public abstract LocalDate calcolaScadenzaPrestito(LocalDate dataInizio);

    /**
     * PER.4
     * @param scadenzaAttuale 
     * @return
     */
    public abstract LocalDate calcolaScadenzaRinnovo(LocalDate scadenzaAttuale);

}