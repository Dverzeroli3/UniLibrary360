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

    /** associazione "possiede" (1) */
    private Volume volume;

    public boolean isDisponibile() {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    /** COP.2: rifiuta le transizioni non previste (OperazioneNonConsentitaException) */
    public void cambiaStato(StatoCopia nuovoStato) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    /** COP.4 */
    public boolean isDismettibile() {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }
}
