package unibg.ul360.dominio;

import java.util.*;

/**
 * Eccezione (extends RuntimeException) sollevata quando una regola di business o una transizione di stato non e' rispettata; la GUI ne mostra il messaggio.
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class OperazioneNonConsentitaException {

    /**
     * Default constructor
     */
    public OperazioneNonConsentitaException() {
    }

    /**
     * es. PRE.1, PRN.1
     */
    private String codiceRegola;

}