package unibg.ul360.servizi;

import java.util.*;

/**
 * UC08, UC09, UC15.
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class UtenteService {

    /**
     * Default constructor
     */
    public UtenteService() {
    }

    /**
     * 
     */
    private UtenteRepository utenti;

    /**
     * 
     */
    private PrestitoRepository prestiti;

    /**
     * UC15, AUT.3
     * @param utente 
     * @param passwordIniziale
     */
    public void registraUtente(UtenteRegistrato utente, String passwordIniziale) {
        // TODO implement here
    }

    /**
     * UC15
     * @param utente
     */
    public void modificaUtente(UtenteRegistrato utente) {
        // TODO implement here
    }

    /**
     * UC15
     * @param utenteId
     */
    public void disattivaUtente(Long utenteId) {
        // TODO implement here
    }

    /**
     * UC15
     * @param utenteId
     */
    public void riattivaUtente(Long utenteId) {
        // TODO implement here
    }

    /**
     * @param identificativo 
     * @return
     */
    public UtenteRegistrato cercaUtente(String identificativo) {
        // TODO implement here
        return null;
    }

    /**
     * UC09, FUN.7
     * @param utente 
     * @param oggi 
     * @return
     */
    public List<String> getAvvisi(UtenteRegistrato utente, LocalDate oggi) {
        // TODO implement here
        return null;
    }

}