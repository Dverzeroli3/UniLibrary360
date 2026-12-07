package unibg.ul360.persistenza;

import java.util.*;

/**
 * 
 */
public interface VolumeRepository {

    /**
     * @param volume
     */
    public abstract void salva(Volume volume);

    /**
     * @param id 
     * @return
     */
    public abstract Volume trovaPerId(Long id);

    /**
     * @param criteri 
     * @return
     */
    public abstract List<Volume> cerca(CriteriRicerca criteri);

    /**
     * @param id
     */
    public abstract void elimina(Long id);

}