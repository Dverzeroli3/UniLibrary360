package unibg.ul360.persistenza;

import java.util.*;

/**
 * 
 */
public interface PrestitoRepository {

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