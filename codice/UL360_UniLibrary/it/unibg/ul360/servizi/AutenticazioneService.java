package unibg.ul360.servizi;

import java.util.*;

/**
 * UC01.
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class AutenticazioneService {

    /**
     * Default constructor
     */
    public AutenticazioneService() {
    }

    /**
     * 
     */
    private UtenteRepository utenti;

    /**
     * 
     */
    private Configurazione config;

    /**
     * 
     */
    private Utente utenteCorrente;

    /**
     * UC01, AUT.1, AUT.2
     * @param identificativo 
     * @param password 
     * @return
     */
    public Utente login(String identificativo, String password) {
        // TODO implement here
        return null;
    }

    /**
     * 
     */
    public void logout() {
        // TODO implement here
    }

    /**
     * @return
     */
    public Utente getUtenteCorrente() {
        // TODO implement here
        return null;
    }

}