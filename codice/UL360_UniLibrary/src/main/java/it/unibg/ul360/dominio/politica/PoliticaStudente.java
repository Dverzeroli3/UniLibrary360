package it.unibg.ul360.dominio.politica;

import it.unibg.ul360.config.Configurazione;
import java.time.LocalDate;

/**
 * Valori PER per gli studenti, letti da Configurazione.
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class PoliticaStudente implements PoliticaPrestito {

    private Configurazione config;

    /** PER.1 */
    @Override
    public int getMaxPrestiti() {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    /** PER.3 */
    @Override
    public int getMaxRinnovi() {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    /** PER.5 */
    @Override
    public int getMaxPrenotazioni() {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    /** PER.2 */
    @Override
    public LocalDate calcolaScadenzaPrestito(LocalDate dataInizio) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    /** PER.4 */
    @Override
    public LocalDate calcolaScadenzaRinnovo(LocalDate scadenzaAttuale) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }
}
