package unibg.ul360.persistenza;

import java.util.*;

/**
 * 
 */
public interface CopiaRepository {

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