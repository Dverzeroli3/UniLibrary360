package unibg.ul360.servizi;

import java.util.*;

/**
 * UC05, UC06, UC11, UC16, UC19, UC25.
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class PrenotazioneService {

    /**
     * Default constructor
     */
    public PrenotazioneService() {
    }

    /**
     * 
     */
    private PrenotazioneRepository prenotazioni;

    /**
     * 
     */
    private VolumeRepository volumi;

    /**
     * 
     */
    private CopiaRepository copie;

    /**
     * 
     */
    private UtenteRepository utenti;

    /**
     * 
     */
    private Configurazione config;

    /**
     * UC05, PRN.1
     * @param utenteId 
     * @param volumeId 
     * @return
     */
    public Prenotazione prenota(Long utenteId, Long volumeId) {
        // TODO implement here
        return null;
    }

    /**
     * UC06, UC16, PRN.2
     * @param prenotazioneId 
     * @param motivo
     */
    public void annulla(Long prenotazioneId, String motivo) {
        // TODO implement here
    }

    /**
     * UC16
     * @param volumeId 
     * @return
     */
    public List<Prenotazione> getCoda(Long volumeId) {
        // TODO implement here
        return null;
    }

    /**
     * UC11
     * @param prenotazioneId 
     * @return
     */
    public int getPosizioneInCoda(Long prenotazioneId) {
        // TODO implement here
        return 0;
    }

    /**
     * UC19, COP.3, PRN.3, PRN.4
     * @param copia
     */
    public void assegnaOppureRendiDisponibile(Copia copia) {
        // TODO implement here
    }

    /**
     * UC25, TMR.3
     * @param oggi 
     * @return
     */
    public int annullaPrenotazioniScadute(LocalDate oggi) {
        // TODO implement here
        return 0;
    }

}