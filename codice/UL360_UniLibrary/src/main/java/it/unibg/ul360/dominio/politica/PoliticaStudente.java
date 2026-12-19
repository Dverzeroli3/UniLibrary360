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
        throw new UnsupportedOperationException("Da implementare");
    }

    /** PER.3 */
    @Override
    public int getMaxRinnovi() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /** PER.5 */
    @Override
    public int getMaxPrenotazioni() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /** PER.2 */
    @Override
    public LocalDate calcolaScadenzaPrestito(LocalDate dataInizio) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /** PER.4 */
    @Override
    public LocalDate calcolaScadenzaRinnovo(LocalDate scadenzaAttuale) {
        throw new UnsupportedOperationException("Da implementare");
    }
}
