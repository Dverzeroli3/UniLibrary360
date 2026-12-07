package it.unibg.ul360.persistenza.jdbc;

import it.unibg.ul360.dominio.Prestito;
import it.unibg.ul360.persistenza.PrestitoRepository;
import java.time.LocalDate;
import java.util.List;

/**
 * Implementazione JDBC/H2 di PrestitoRepository.
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class PrestitoRepositoryJdbc implements PrestitoRepository {

    private GestoreDatabase db;

    @Override
    public void salva(Prestito prestito) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    @Override
    public Prestito trovaPerId(Long id) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    @Override
    public List<Prestito> trovaPerUtente(Long utenteId) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    @Override
    public List<Prestito> trovaInCorsoConScadenzaPrima(LocalDate data) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }
}
