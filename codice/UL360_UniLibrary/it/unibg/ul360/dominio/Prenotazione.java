package unibg.ul360.dominio;

import java.util.*;

/**
 * UC05, UC06, UC16, UC19, UC25.
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class Prenotazione {

    /**
     * Default constructor
     */
    public Prenotazione() {
    }

    /**
     * 
     */
    private Long id;

    /**
     * 
     */
    private LocalDateTime dataRichiesta;

    /**
     * 
     */
    private LocalDate dataAssegnazione;

    /**
     * 
     */
    private LocalDate termineRitiro;

    /**
     * 
     */
    private StatoPrenotazione stato;

    /**
     * PRN.2
     */
    private String motivoAnnullamento;

    /**
     * PRN.3
     * @param copia 
     * @param termineRitiro
     */
    public void assegnaCopia(Copia copia, LocalDate termineRitiro) {
        // TODO implement here
    }

    /**
     * PRN.2
     * @param motivo
     */
    public void annulla(String motivo) {
        // TODO implement here
    }

    /**
     * PRE.2
     */
    public void soddisfa() {
        // TODO implement here
    }

    /**
     * TMR.3
     */
    public void decadi() {
        // TODO implement here
    }

    /**
     * @return
     */
    public boolean isAttiva() {
        // TODO implement here
        return false;
    }

}