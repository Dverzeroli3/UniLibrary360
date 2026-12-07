package unibg.ul360.persistenza;

import java.util.*;

/**
 * 
 */
public interface UtenteRepository {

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