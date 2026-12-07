package it.unibg.ul360.persistenza;

import it.unibg.ul360.dominio.CriteriRicerca;
import it.unibg.ul360.dominio.Volume;
import java.util.List;

/**
 * VolumeRepository
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public interface VolumeRepository {

    void salva(Volume volume);

    Volume trovaPerId(Long id);

    List<Volume> cerca(CriteriRicerca criteri);

    void elimina(Long id);
}
