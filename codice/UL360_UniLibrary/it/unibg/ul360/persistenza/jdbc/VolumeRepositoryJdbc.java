package unibg.ul360.persistenza.jdbc;

import java.util.*;

/**
 * Implementazione JDBC/H2 di VolumeRepository.
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class VolumeRepositoryJdbc implements VolumeRepository {

    /**
     * Default constructor
     */
    public VolumeRepositoryJdbc() {
    }

    /**
     * 
     */
    private GestoreDatabase db;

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