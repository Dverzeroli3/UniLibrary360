package it.unibg.ul360.dominio;

import it.unibg.ul360.dominio.politica.PoliticaPrestito;
import java.time.LocalDate;
import java.util.List;

/**
 * Studente o Docente. Le regole che dipendono dal tipo sono delegate a PoliticaPrestito (Strategy).
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public abstract class UtenteRegistrato extends Utente {

    /** false = disattivato (AUT.3) */
    private boolean attivo;

    /** associazione "effettua" (0..*) */
    private List<Prestito> prestiti;

    /** associazione "richiede" (0..*) */
    private List<Prenotazione> prenotazioni;

    /** associazione "riceve" (0..*) */
    private List<Sanzione> sanzioni;

    /** associazione "segue" (1) */
    private PoliticaPrestito politica;

    public boolean isAttivo() {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    public void disattiva() {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    public void riattiva() {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    /** FUN.5: almeno una sanzione da pagare o un prestito scaduto */
    public boolean isBloccato(LocalDate oggi) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    /** UC08: attivo, non bloccato e prestiti in corso < politica.getMaxPrestiti() */
    public boolean isIdoneo(LocalDate oggi) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    public List<Prestito> getPrestitiInCorso() {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    public List<Prenotazione> getPrenotazioniAttive() {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    public List<Sanzione> getSanzioniDaPagare() {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }
}
