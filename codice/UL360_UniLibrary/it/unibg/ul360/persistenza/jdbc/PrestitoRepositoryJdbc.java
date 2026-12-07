package unibg.ul360.persistenza.jdbc;

import java.util.*;

/**
 * Implementazione JDBC/H2 di PrestitoRepository.
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class PrestitoRepositoryJdbc implements PrestitoRepository {

    /**
     * Default constructor
     */
    public PrestitoRepositoryJdbc() {
    }

    /**
     * 
     */
    private GestoreDatabase db;

    /**
     * @param prestito
     */
    public abstract void salva(Prestito prestito);

    /**
     * @param id 
     * @return
     */
    public abstract Prestito trovaPerId(Long id);

    /**
     * @param utenteId 
     * @return
     */
    public abstract List<Prestito> trovaPerUtente(Long utenteId);

    /**
     * @param data 
     * @return
     */
    public abstract List<Prestito> trovaInCorsoConScadenzaPrima(LocalDate data);

}