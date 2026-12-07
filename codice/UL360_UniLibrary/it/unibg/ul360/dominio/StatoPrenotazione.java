package unibg.ul360.dominio;

/**
 * Stati della Prenotazione (Doc. 3, macchina a stati della Prenotazione).
 */
public enum StatoPrenotazione {
    IN_CODA,
    COPIA_ASSEGNATA,
    SODDISFATTA,
    ANNULLATA,
    DECADUTA
}