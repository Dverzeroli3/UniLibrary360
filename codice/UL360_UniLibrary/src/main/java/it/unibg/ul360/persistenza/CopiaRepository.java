package it.unibg.ul360.persistenza;

import it.unibg.ul360.dominio.Copia;
import java.util.List;

/**
 * CopiaRepository
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public interface CopiaRepository {

    void salva(Copia copia);

    Copia trovaPerId(Long id);

    List<Copia> trovaPerVolume(Long volumeId);

    Copia trovaPerNumeroInventario(String numero);
}
