package it.unibg.ul360.dominio;

import java.util.List;

/**
 * Titolo del catalogo (UC02, UC03, UC13).
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class Volume {

    private Long id;

    /** facoltativo (CAT.3) */
    private String isbn;

    private String titolo;

    /** autori separati da virgola */
    private String autori;

    private String editore;

    private int annoPubblicazione;

    private String argomento;

    private List<Copia> copie;

    private List<Prenotazione> coda;

    public List<Copia> getCopieDisponibili() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /** UC04 */
    public boolean hasCopieDisponibili() {
        throw new UnsupportedOperationException("Da implementare");
    }

    public Prenotazione getPrimoInCoda() {
        throw new UnsupportedOperationException("Da implementare");
    }

    public int getPosizioneInCoda(Prenotazione prenotazione) {
        throw new UnsupportedOperationException("Da implementare");
    }

    public void accoda(Prenotazione prenotazione) {
        throw new UnsupportedOperationException("Da implementare");
    }

    public void rimuoviDaCoda(Prenotazione prenotazione) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /** CAT.4 */
    public boolean isRimovibile() {
        throw new UnsupportedOperationException("Da implementare");
    }
}
