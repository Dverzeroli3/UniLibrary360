package it.unibg.ul360.dominio.politica;

import java.time.LocalDate;

/**
 * Strategy: regole di prestito che dipendono dal tipo di utente (PER.1-PER.5).
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public interface PoliticaPrestito {

    /** PER.1 */
    int getMaxPrestiti();

    /** PER.3 */
    int getMaxRinnovi();

    /** PER.5 */
    int getMaxPrenotazioni();

    /** PER.2 */
    LocalDate calcolaScadenzaPrestito(LocalDate dataInizio);

    /** PER.4 */
    LocalDate calcolaScadenzaRinnovo(LocalDate scadenzaAttuale);
}
