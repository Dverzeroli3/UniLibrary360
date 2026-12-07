package it.unibg.ul360.persistenza;

import it.unibg.ul360.dominio.Utente;
import it.unibg.ul360.dominio.UtenteRegistrato;
import java.util.List;

/**
 * UtenteRepository
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public interface UtenteRepository {

    void salva(Utente utente);

    Utente trovaPerId(Long id);

    Utente trovaPerIdentificativo(String identificativo);

    List<UtenteRegistrato> trovaUtentiRegistrati();
}
