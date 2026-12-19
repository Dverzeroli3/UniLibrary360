package it.unibg.ul360.dominio;

/**
 * Esemplare fisico di un Volume (UC14).
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class Copia {

    private Long id;

    private String numeroInventario;

    private String collocazione;

    private StatoCopia stato;

    private Volume volume;

    public boolean isDisponibile() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /** COP.2 */
    public void cambiaStato(StatoCopia nuovoStato) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /** COP.4 */
    public boolean isDismettibile() {
        throw new UnsupportedOperationException("Da implementare");
    }
}
