package it.unibg.ul360.servizi;

import it.unibg.ul360.dominio.UtenteRegistrato;
import it.unibg.ul360.persistenza.PrestitoRepository;
import it.unibg.ul360.persistenza.UtenteRepository;
import java.time.LocalDate;
import java.util.List;

/**
 * UC08, UC09, UC15.
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class UtenteService {

    private UtenteRepository utenti;

    private PrestitoRepository prestiti;

    /** UC15, AUT.3 */
    public void registraUtente(UtenteRegistrato utente, String passwordIniziale) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    /** UC15 */
    public void modificaUtente(UtenteRegistrato utente) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    /** UC15 */
    public void disattivaUtente(Long utenteId) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    /** UC15 */
    public void riattivaUtente(Long utenteId) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    public UtenteRegistrato cercaUtente(String identificativo) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    /** UC09, FUN.7 */
    public List<String> getAvvisi(UtenteRegistrato utente, LocalDate oggi) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }
}
