package it.unibg.ul360.dominio;

import java.time.LocalDateTime;

/**
 * Chiunque acceda al sistema (UC01 Autenticarsi).
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public abstract class Utente {

    private Long id;

    private String nome;

    private String cognome;

    private String email;

    private String passwordHash;

    private int tentativiFalliti;

    /** AUT.2 */
    private LocalDateTime accessoBloccatoFino;

    /** AUT.1 */
    public boolean verificaPassword(String password) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    /** AUT.2 */
    public void registraAccessoFallito(int maxTentativi, int minutiBlocco, LocalDateTime ora) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    public void azzeraTentativi() {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    /** AUT.2 */
    public boolean isAccessoBloccato(LocalDateTime ora) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    public abstract String getIdentificativo();
}
