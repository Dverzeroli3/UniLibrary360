package unibg.ul360.persistenza.jdbc;

import java.util.*;

/**
 * Implementazione JDBC/H2 di SanzioneRepository.
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class SanzioneRepositoryJdbc implements SanzioneRepository {

    /**
     * Default constructor
     */
    public SanzioneRepositoryJdbc() {
    }

    /**
     * 
     */
    private GestoreDatabase db;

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