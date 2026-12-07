package unibg.ul360.persistenza.jdbc;

import java.util.*;

/**
 * Implementazione JDBC/H2 di CopiaRepository.
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class CopiaRepositoryJdbc implements CopiaRepository {

    /**
     * Default constructor
     */
    public CopiaRepositoryJdbc() {
    }

    /**
     * 
     */
    private GestoreDatabase db;

    /**
     * @param copia
     */
    public abstract void salva(Copia copia);

    /**
     * @param id 
     * @return
     */
    public abstract Copia trovaPerId(Long id);

    /**
     * @param volumeId 
     * @return
     */
    public abstract List<Copia> trovaPerVolume(Long volumeId);

    /**
     * @param numero 
     * @return
     */
    public abstract Copia trovaPerNumeroInventario(String numero);

}