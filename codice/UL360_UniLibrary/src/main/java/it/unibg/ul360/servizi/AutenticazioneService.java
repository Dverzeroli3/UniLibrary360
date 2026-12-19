package it.unibg.ul360.servizi;

import it.unibg.ul360.config.Configurazione;
import it.unibg.ul360.dominio.Utente;
import it.unibg.ul360.persistenza.UtenteRepository;

/**
 * UC01.
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class AutenticazioneService {

    private UtenteRepository utenti;

    private Configurazione config;

    private Utente utenteCorrente;

    /** UC01, AUT.1, AUT.2 */
    public Utente login(String identificativo, String password) {
        throw new UnsupportedOperationException("Da implementare");
    }

    public void logout() {
        throw new UnsupportedOperationException("Da implementare");
    }

    public Utente getUtenteCorrente() {
        throw new UnsupportedOperationException("Da implementare");
    }
}
