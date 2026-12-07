package it.unibg.ul360.persistenza;

import it.unibg.ul360.dominio.Prestito;
import java.time.LocalDate;
import java.util.List;

/**
 * PrestitoRepository
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public interface PrestitoRepository {

    void salva(Prestito prestito);

    Prestito trovaPerId(Long id);

    List<Prestito> trovaPerUtente(Long utenteId);

    List<Prestito> trovaInCorsoConScadenzaPrima(LocalDate data);
}
