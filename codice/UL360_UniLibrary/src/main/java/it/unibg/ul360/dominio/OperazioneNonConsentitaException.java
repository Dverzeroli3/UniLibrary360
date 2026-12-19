package it.unibg.ul360.dominio;

/**
 * Violazione di una regola di business o di una transizione di stato.
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class OperazioneNonConsentitaException extends RuntimeException {

    /** es. PRE.1, PRN.1 */
    private String codiceRegola;

    private static final long serialVersionUID = 1L;

    public OperazioneNonConsentitaException(String messaggio, String codiceRegola) {
        super(messaggio);
        this.codiceRegola = codiceRegola;
    }

    public String getCodiceRegola() {
        return codiceRegola;
    }
}
