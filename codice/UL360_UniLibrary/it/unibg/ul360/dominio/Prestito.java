package unibg.ul360.dominio;

import java.util.*;

/**
 * UC17, UC18, UC07, UC24.
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class Prestito {

    /**
     * Default constructor
     */
    public Prestito() {
    }

    /**
     * 
     */
    private Long id;

    /**
     * 
     */
    private LocalDate dataInizio;

    /**
     * 
     */
    private LocalDate dataScadenza;

    /**
     * 
     */
    private LocalDate dataRestituzione;

    /**
     * 
     */
    private int numeroRinnovi;

    /**
     * 
     */
    private StatoPrestito stato;

    /**
     * PRE.3
     * @param nuovaScadenza
     */
    public void rinnova(LocalDate nuovaScadenza) {
        // TODO implement here
    }

    /**
     * PRE.4
     * @param dataRestituzione
     */
    public void chiudi(LocalDate dataRestituzione) {
        // TODO implement here
    }

    /**
     * TMR.2
     */
    public void segnaScaduto() {
        // TODO implement here
    }

    /**
     * @param oggi 
     * @return
     */
    public boolean isScaduto(LocalDate oggi) {
        // TODO implement here
        return false;
    }

    /**
     * SAN.2
     * @param oggi 
     * @return
     */
    public int getGiorniRitardo(LocalDate oggi) {
        // TODO implement here
        return 0;
    }

}