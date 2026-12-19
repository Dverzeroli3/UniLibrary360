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
        throw new UnsupportedOperationException("Da implementare");
    }

    @Override
    public Utente trovaPerId(Long id) {
        throw new UnsupportedOperationException("Da implementare");
    }

    @Override
    public Utente trovaPerIdentificativo(String identificativo) {
        throw new UnsupportedOperationException("Da implementare");
    }

    @Override
    public List<UtenteRegistrato> trovaUtentiRegistrati() {
        throw new UnsupportedOperationException("Da implementare");
    }
}
