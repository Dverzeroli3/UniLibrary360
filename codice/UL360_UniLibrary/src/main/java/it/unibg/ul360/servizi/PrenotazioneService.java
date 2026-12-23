package it.unibg.ul360.servizi;

import it.unibg.ul360.config.Configurazione;
import it.unibg.ul360.dominio.Copia;
import it.unibg.ul360.dominio.Prenotazione;
import it.unibg.ul360.dominio.UtenteRegistrato;
import it.unibg.ul360.persistenza.CopiaRepository;
import it.unibg.ul360.persistenza.PrenotazioneRepository;
import it.unibg.ul360.persistenza.UtenteRepository;
import it.unibg.ul360.persistenza.VolumeRepository;
import java.time.LocalDate;
import java.util.List;

/**
 * UC05, UC06, UC11, UC16, UC17, UC19, UC25.
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class PrenotazioneService {

    private PrenotazioneRepository prenotazioni;

    private VolumeRepository volumi;

    private CopiaRepository copie;

    private UtenteRepository utenti;

    private Configurazione config;

    /** UC05, PRN.1 */
    public Prenotazione prenota(Long utenteId, Long volumeId) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /** UC06, UC16, PRN.2 */
    public void annulla(Long prenotazioneId, String motivo) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /** UC16 */
    public List<Prenotazione> getCoda(Long volumeId) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /** UC11 */
    public int getPosizioneInCoda(Long prenotazioneId) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /** UC19, COP.3, PRN.3, PRN.4 */
    public void assegnaOppureRendiDisponibile(Copia copia) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /** UC25, TMR.3 */
    public int annullaPrenotazioniScadute(LocalDate oggi) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /** UC17, PRE.2: la prenotazione dell'utente su questa copia diventa SODDISFATTA e viene salvata. */
    public void soddisfaPrenotazione(UtenteRegistrato utente, Copia copia) {
        throw new UnsupportedOperationException("Da implementare");
    }
}
