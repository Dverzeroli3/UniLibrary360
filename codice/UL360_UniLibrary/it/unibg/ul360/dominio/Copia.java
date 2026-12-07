package unibg.ul360.dominio;

import java.util.*;

/**
 * Esemplare fisico di un Volume (UC14).
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class Copia {

    /**
     * Default constructor
     */
    public Copia() {
    }

    /**
     * 
     */
    private Long id;

    /**
     * 
     */
    private String numeroInventario;

    /**
     * 
     */
    private String collocazione;

    /**
     * 
     */
    private StatoCopia stato;

    /**
     * @return
     */
    public boolean isDisponibile() {
        // TODO implement here
        return false;
    }

    /**
     * COP.2: rifiuta le transizioni non previste (OperazioneNonConsentitaException)
     * @param nuovoStato
     */
    public void cambiaStato(StatoCopia nuovoStato) {
        // TODO implement here
    }

    /**
     * COP.4
     * @return
     */
    public boolean isDismettibile() {
        // TODO implement here
        return false;
    }

}