package it.unibg.ul360.persistenza.jdbc;

import it.unibg.ul360.dominio.CriteriRicerca;
import it.unibg.ul360.dominio.Volume;
import it.unibg.ul360.persistenza.VolumeRepository;
import java.util.List;

/**
 * Implementazione JDBC/H2 di VolumeRepository.
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class VolumeRepositoryJdbc implements VolumeRepository {

    private GestoreDatabase db;

    @Override
    public void salva(Volume volume) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    @Override
    public Volume trovaPerId(Long id) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    @Override
    public List<Volume> cerca(CriteriRicerca criteri) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    @Override
    public void elimina(Long id) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }
}
