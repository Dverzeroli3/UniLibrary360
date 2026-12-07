package unibg.ul360.servizi;

import java.util.*;

/**
 * Attore 'Timer di sistema' (UC24, UC25).
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class ControlloAutomaticoService {

    /**
     * Default constructor
     */
    public ControlloAutomaticoService() {
    }

    /**
     * 
     */
    private PrestitoService prestiti;

    /**
     * 
     */
    private PrenotazioneService prenotazioni;

    /**
     * 
     */
    private Configurazione config;

    /**
     * 
     */
    private LocalDate ultimoControllo;

    /**
     * Controllo all'avvio e poi ogni PER.10 ore (TMR.1)
     */
    public void avvia() {
        // TODO implement here
    }

    /**
     * 
     */
    public void ferma() {
        // TODO implement here
    }

    /**
     * UC24, UC25; idempotente nello stesso giorno
     * @param oggi
     */
    public void eseguiControllo(LocalDate oggi) {
        // TODO implement here
    }

}