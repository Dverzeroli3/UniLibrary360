package it.unibg.ul360.persistenza.jdbc;

import it.unibg.ul360.dominio.Utente;
import it.unibg.ul360.dominio.UtenteRegistrato;
import it.unibg.ul360.persistenza.UtenteRepository;
import java.util.List;

/**
 * Implementazione JDBC/H2 di UtenteRepository.
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class UtenteRepositoryJdbc implements UtenteRepository {

    private GestoreDatabase db;

    @Override
    public void salva(Utente utente) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    @Override
    public Utente trovaPerId(Long id) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    @Override
    public Utente trovaPerIdentificativo(String identificativo) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    @Override
    public List<UtenteRegistrato> trovaUtentiRegistrati() {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }
}
