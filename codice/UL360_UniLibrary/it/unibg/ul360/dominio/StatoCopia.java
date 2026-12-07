package unibg.ul360.dominio;

/**
 * Stati della Copia (Doc. 3, macchina a stati della Copia; COP.2).
 */
public enum StatoCopia {
    DISPONIBILE,
    IN_PRESTITO,
    ASSEGNATA,
    DANNEGGIATA,
    IN_RIPARAZIONE,
    DISMESSA
}