package unibg.ul360.dominio;

import java.util.*;

/**
 * Criteri combinabili della ricerca nel catalogo (CAT.1, UC02).
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class CriteriRicerca {

    /**
     * Default constructor
     */
    public CriteriRicerca() {
    }

    /**
     * 
     */
    private String titolo;

    /**
     * 
     */
    private String autore;

    /**
     * 
     */
    private String isbn;

    /**
     * 
     */
    private String editore;

    /**
     * 
     */
    private String argomento;

    /**
     * @return
     */
    public boolean isVuoto() {
        // TODO implement here
        return false;
    }

}