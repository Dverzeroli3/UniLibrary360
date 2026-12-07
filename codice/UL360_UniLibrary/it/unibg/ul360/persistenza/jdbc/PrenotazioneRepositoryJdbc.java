package unibg.ul360.persistenza.jdbc;

import java.util.*;

/**
 * Implementazione JDBC/H2 di PrenotazioneRepository.
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class PrenotazioneRepositoryJdbc implements PrenotazioneRepository {

    /**
     * Default constructor
     */
    public PrenotazioneRepositoryJdbc() {
    }

    /**
     * 
     */
    private GestoreDatabase db;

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