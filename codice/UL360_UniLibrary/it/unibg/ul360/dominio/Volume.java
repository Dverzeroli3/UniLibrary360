package unibg.ul360.dominio;

import java.util.*;

/**
 * Titolo del catalogo (UC02, UC03, UC13).
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class Volume {

    /**
     * Default constructor
     */
    public Volume() {
    }

    /**
     * 
     */
    private Long id;

    /**
     * facoltativo (CAT.3)
     */
    private String isbn;

    /**
     * 
     */
    private String titolo;

    /**
     * autori separati da virgola
     */
    private String autori;

    /**
     * 
     */
    private String editore;

    /**
     * 
     */
    private int annoPubblicazione;

    /**
     * 
     */
    private String argomento;

    /**
     * @return
     */
    public List<Copia> getCopieDisponibili() {
        // TODO implement here
        return null;
    }

    /**
     * UC04
     * @return
     */
    public boolean hasCopieDisponibili() {
        // TODO implement here
        return false;
    }

    /**
     * @return
     */
    public Prenotazione getPrimoInCoda() {
        // TODO implement here
        return null;
    }

    /**
     * @param prenotazione 
     * @return
     */
    public int getPosizioneInCoda(Prenotazione prenotazione) {
        // TODO implement here
        return 0;
    }

    /**
     * @param prenotazione
     */
    public void accoda(Prenotazione prenotazione) {
        // TODO implement here
    }

    /**
     * @param prenotazione
     */
    public void rimuoviDaCoda(Prenotazione prenotazione) {
        // TODO implement here
    }

    /**
     * CAT.4
     * @return
     */
    public boolean isRimovibile() {
        // TODO implement here
        return false;
    }

}