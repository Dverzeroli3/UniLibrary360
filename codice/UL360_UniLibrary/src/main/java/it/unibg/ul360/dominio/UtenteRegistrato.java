package it.unibg.ul360.dominio;

import it.unibg.ul360.dominio.politica.PoliticaPrestito;
import java.time.LocalDate;
import java.util.List;

/**
 * Studente o Docente; regole per tipo in PoliticaPrestito (Strategy).
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public abstract class UtenteRegistrato extends Utente {

    /** false = disattivato (AUT.3) */
    private boolean attivo;

    private List<Prestito> prestiti;

    private List<Prenotazione> prenotazioni;

    private List<Sanzione> sanzioni;

    private PoliticaPrestito politica;

    public boolean isAttivo() {
        throw new UnsupportedOperationException("Da implementare");
    }

    public void disattiva() {
        throw new UnsupportedOperationException("Da implementare");
    }

    public void riattiva() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /** FUN.5: sanzione da pagare o prestito scaduto. */
    public boolean isBloccato(LocalDate oggi) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /** UC08: attivo, non bloccato, sotto il limite prestiti. */
    public boolean isIdoneo(LocalDate oggi) {
        throw new UnsupportedOperationException("Da implementare");
    }

    public List<Prestito> getPrestitiInCorso() {
        throw new UnsupportedOperationException("Da implementare");
    }

    public List<Prenotazione> getPrenotazioniAttive() {
        throw new UnsupportedOperationException("Da implementare");
    }

    public List<Sanzione> getSanzioniDaPagare() {
        throw new UnsupportedOperationException("Da implementare");
    }
}
