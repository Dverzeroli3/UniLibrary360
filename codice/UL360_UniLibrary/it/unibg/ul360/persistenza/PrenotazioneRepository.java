package unibg.ul360.persistenza;

import java.util.*;

/**
 * 
 */
public interface PrenotazioneRepository {

    /**
     * @param prenotazione
     */
    public abstract void salva(Prenotazione prenotazione);

    /**
     * @param id 
     * @return
     */
    public abstract Prenotazione trovaPerId(Long id);

    /**
     * @param volumeId 
     * @return
     */
    public abstract List<Prenotazione> trovaCodaPerVolume(Long volumeId);

    /**
     * @param oggi 
     * @return
     */
    public abstract List<Prenotazione> trovaAssegnateConTermineScaduto(LocalDate oggi);

}