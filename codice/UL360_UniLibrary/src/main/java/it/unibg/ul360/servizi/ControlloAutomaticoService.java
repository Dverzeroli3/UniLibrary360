package it.unibg.ul360.servizi;

import it.unibg.ul360.config.Configurazione;
import java.time.LocalDate;

/**
 * Attore 'Timer di sistema' (UC24, UC25).
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class ControlloAutomaticoService {

    private PrestitoService prestiti;

    private PrenotazioneService prenotazioni;

    private Configurazione config;

    private LocalDate ultimoControllo;

    /** Controllo all'avvio e poi ogni PER.10 ore (TMR.1) */
    public void avvia() {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    public void ferma() {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    /** UC24, UC25; idempotente nello stesso giorno */
    public void eseguiControllo(LocalDate oggi) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }
}
