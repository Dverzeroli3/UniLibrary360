package it.unibg.ul360.dominio;

/**
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class Studente extends UtenteRegistrato {

    private String matricola;

    private String corsoDiLaurea;

    @Override
    public String getIdentificativo() {
        throw new UnsupportedOperationException("Da implementare");
    }
}
