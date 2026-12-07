package unibg.ul360.dominio;

import java.util.*;

/**
 * Chiunque acceda al sistema (UC01 Autenticarsi).
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public abstract class Utente {

    /**
     * Default constructor
     */
    public Utente() {
    }

    /**
     * 
     */
    private Long id;

    /**
     * 
     */
    private String nome;

    /**
     * 
     */
    private String cognome;

    /**
     * 
     */
    private String email;

    /**
     * 
     */
    private String passwordHash;

    /**
     * 
     */
    private int tentativiFalliti;

    /**
     * AUT.2
     */
    private LocalDateTime accessoBloccatoFino;

    /**
     * AUT.1
     * @param password 
     * @return
     */
    public boolean verificaPassword(String password) {
        // TODO implement here
        return false;
    }

    /**
     * AUT.2
     * @param maxTentativi 
     * @param minutiBlocco 
     * @param ora
     */
    public void registraAccessoFallito(int maxTentativi, int minutiBlocco, LocalDateTime ora) {
        // TODO implement here
    }

    /**
     * 
     */
    public void azzeraTentativi() {
        // TODO implement here
    }

    /**
     * AUT.2
     * @param ora 
     * @return
     */
    public boolean isAccessoBloccato(LocalDateTime ora) {
        // TODO implement here
        return false;
    }

    /**
     * @return
     */
    public abstract String getIdentificativo();

}