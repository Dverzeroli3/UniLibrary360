package it.unibg.ul360.dominio;

/**
 * Stati della Prenotazione (Doc. 3, macchina a stati della Prenotazione).
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public enum StatoPrenotazione {

    IN_CODA,
    COPIA_ASSEGNATA,
    SODDISFATTA,
    ANNULLATA,
    DECADUTA
}
