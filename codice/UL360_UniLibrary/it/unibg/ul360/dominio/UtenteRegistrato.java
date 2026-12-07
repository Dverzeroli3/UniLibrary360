package unibg.ul360.dominio;

import java.util.*;

/**
 * Studente o Docente. Le regole che dipendono dal tipo sono delegate a PoliticaPrestito (Strategy).
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public abstract class UtenteRegistrato extends Utente {

    /**
     * Default constructor
     */
    public UtenteRegistrato() {
    }

    /**
     * false = disattivato (AUT.3)
     */
    private boolean attivo;

    /**
     * @return
     */
    public boolean isAttivo() {
        // TODO implement here
        return false;
    }

    /**
     * 
     */
    public void disattiva() {
        // TODO implement here
    }

    /**
     * 
     */
    public void riattiva() {
        // TODO implement here
    }

    /**
     * FUN.5: almeno una sanzione da pagare o un prestito scaduto
     * @param oggi 
     * @return
     */
    public boolean isBloccato(LocalDate oggi) {
        // TODO implement here
        return false;
    }

    /**
     * UC08: attivo, non bloccato e prestiti in corso < politica.getMaxPrestiti()
     * @param oggi 
     * @return
     */
    public boolean isIdoneo(LocalDate oggi) {
        // TODO implement here
        return false;
    }

    /**
     * @return
     */
    public List<Prestito> getPrestitiInCorso() {
        // TODO implement here
        return null;
    }

    /**
     * @return
     */
    public List<Prenotazione> getPrenotazioniAttive() {
        // TODO implement here
        return null;
    }

    /**
     * @return
     */
    public List<Sanzione> getSanzioniDaPagare() {
        // TODO implement here
        return null;
    }

    /**
     * @return
     */
    public abstract String getIdentificativo();

}