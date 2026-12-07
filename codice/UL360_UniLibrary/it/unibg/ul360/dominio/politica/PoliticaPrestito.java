package unibg.ul360.dominio.politica;

import java.util.*;

/**
 * Strategy: regole di prestito che dipendono dal tipo di utente (PER.1-PER.5).
 */
public interface PoliticaPrestito {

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