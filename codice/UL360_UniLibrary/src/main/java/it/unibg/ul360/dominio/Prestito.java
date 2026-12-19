package it.unibg.ul360.dominio;

import java.time.LocalDate;

/**
 * UC17, UC18, UC07, UC24.
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class Prestito {

    private Long id;

    private LocalDate dataInizio;

    private LocalDate dataScadenza;

    private LocalDate dataRestituzione;

    private int numeroRinnovi;

    private StatoPrestito stato;

    private UtenteRegistrato utente;

    private Copia copia;

    /** PRE.3 */
    public void rinnova(LocalDate nuovaScadenza) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /** PRE.4 */
    public void chiudi(LocalDate dataRestituzione) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /** TMR.2 */
    public void segnaScaduto() {
        throw new UnsupportedOperationException("Da implementare");
    }

    public boolean isScaduto(LocalDate oggi) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /** SAN.2 */
    public int getGiorniRitardo(LocalDate oggi) {
        throw new UnsupportedOperationException("Da implementare");
    }
}
