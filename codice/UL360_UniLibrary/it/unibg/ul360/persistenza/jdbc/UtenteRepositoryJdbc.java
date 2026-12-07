package unibg.ul360.persistenza.jdbc;

import java.util.*;

/**
 * Implementazione JDBC/H2 di UtenteRepository.
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class UtenteRepositoryJdbc implements UtenteRepository {

    /**
     * Default constructor
     */
    public UtenteRepositoryJdbc() {
    }

    /**
     * 
     */
    private GestoreDatabase db;

    /**
     * @param utente
     */
    public abstract void salva(Utente utente);

    /**
     * @param id 
     * @return
     */
    public abstract Utente trovaPerId(Long id);

    /**
     * @param identificativo 
     * @return
     */
    public abstract Utente trovaPerIdentificativo(String identificativo);

    /**
     * @return
     */
    public abstract List<UtenteRegistrato> trovaUtentiRegistrati();

}