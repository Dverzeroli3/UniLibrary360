package it.unibg.ul360.dominio;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * UC05, UC06, UC16, UC19, UC25.
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class Prenotazione {

    private Long id;

    private LocalDateTime dataRichiesta;

    private LocalDate dataAssegnazione;

    private LocalDate termineRitiro;

    private StatoPrenotazione stato;

    /** PRN.2 */
    private String motivoAnnullamento;

    private UtenteRegistrato utente;

    private Volume volume;

    private Copia copiaAssegnata;

    /** PRN.3 */
    public void assegnaCopia(Copia copia, LocalDate termineRitiro) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /** PRN.2 */
    public void annulla(String motivo) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /** PRE.2 */
    public void soddisfa() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /** TMR.3 */
    public void decadi() {
        throw new UnsupportedOperationException("Da implementare");
    }

    public boolean isAttiva() {
        throw new UnsupportedOperationException("Da implementare");
    }
}
