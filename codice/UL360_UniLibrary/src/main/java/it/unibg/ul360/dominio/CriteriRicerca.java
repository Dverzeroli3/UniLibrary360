package it.unibg.ul360.dominio;

/**
 * Criteri combinabili della ricerca nel catalogo (CAT.1, UC02).
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class CriteriRicerca {

    private String titolo;

    private String autore;

    private String isbn;

    private String editore;

    private String argomento;

    public boolean isVuoto() {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }
}
