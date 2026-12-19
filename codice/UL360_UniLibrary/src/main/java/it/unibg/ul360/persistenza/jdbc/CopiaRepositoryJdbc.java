package it.unibg.ul360.persistenza.jdbc;

import it.unibg.ul360.dominio.Copia;
import it.unibg.ul360.persistenza.CopiaRepository;
import java.util.List;

/**
 * Implementazione JDBC/H2 di CopiaRepository.
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class CopiaRepositoryJdbc implements CopiaRepository {

    private GestoreDatabase db;

    @Override
    public void salva(Copia copia) {
        throw new UnsupportedOperationException("Da implementare");
    }

    @Override
    public Copia trovaPerId(Long id) {
        throw new UnsupportedOperationException("Da implementare");
    }

    @Override
    public List<Copia> trovaPerVolume(Long volumeId) {
        throw new UnsupportedOperationException("Da implementare");
    }

    @Override
    public Copia trovaPerNumeroInventario(String numero) {
        throw new UnsupportedOperationException("Da implementare");
    }
}
