package unibg.ul360.persistenza;

import java.util.*;

/**
 * 
 */
public interface SanzioneRepository {

    /**
     * @param sanzione
     */
    public abstract void salva(Sanzione sanzione);

    /**
     * @param id 
     * @return
     */
    public abstract Sanzione trovaPerId(Long id);

    /**
     * @param utenteId 
     * @return
     */
    public abstract List<Sanzione> trovaPerUtente(Long utenteId);

}