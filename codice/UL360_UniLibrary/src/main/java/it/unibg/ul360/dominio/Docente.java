package it.unibg.ul360.dominio;

/**
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class Docente extends UtenteRegistrato {

    private String codiceDocente;

    private String dipartimento;

    @Override
    public String getIdentificativo() {
        throw new UnsupportedOperationException("Da implementare");
    }
}
