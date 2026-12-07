package it.unibg.ul360.persistenza.jdbc;

import it.unibg.ul360.dominio.Prenotazione;
import it.unibg.ul360.persistenza.PrenotazioneRepository;
import java.time.LocalDate;
import java.util.List;

/**
 * Implementazione JDBC/H2 di PrenotazioneRepository.
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class PrenotazioneRepositoryJdbc implements PrenotazioneRepository {

    private GestoreDatabase db;

    @Override
    public void salva(Prenotazione prenotazione) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    @Override
    public Prenotazione trovaPerId(Long id) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    @Override
    public List<Prenotazione> trovaCodaPerVolume(Long volumeId) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    @Override
    public List<Prenotazione> trovaAssegnateConTermineScaduto(LocalDate oggi) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }
}
