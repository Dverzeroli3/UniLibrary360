package it.unibg.ul360.persistenza.jdbc;

import it.unibg.ul360.dominio.Sanzione;
import it.unibg.ul360.persistenza.SanzioneRepository;
import java.util.List;

/**
 * Implementazione JDBC/H2 di SanzioneRepository.
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class SanzioneRepositoryJdbc implements SanzioneRepository {

    private GestoreDatabase db;

    @Override
    public void salva(Sanzione sanzione) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    @Override
    public Sanzione trovaPerId(Long id) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    @Override
    public List<Sanzione> trovaPerUtente(Long utenteId) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }
}
