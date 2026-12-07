package it.unibg.ul360.dominio;

/**
 * Stati della Copia (Doc. 3, macchina a stati della Copia; COP.2).
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public enum StatoCopia {

    DISPONIBILE,
    IN_PRESTITO,
    ASSEGNATA,
    DANNEGGIATA,
    IN_RIPARAZIONE,
    DISMESSA
}
