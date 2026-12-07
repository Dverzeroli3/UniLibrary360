package unibg.ul360.servizi;

import java.util.*;

/**
 * UC07, UC10, UC17, UC18, UC24.
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class PrestitoService {

    /**
     * Default constructor
     */
    public PrestitoService() {
    }

    /**
     * 
     */
    private PrestitoRepository prestiti;

    /**
     * 
     */
    private CopiaRepository copie;

    /**
     * 
     */
    private UtenteRepository utenti;

    /**
     * 
     */
    private PrenotazioneService prenotazioni;

    /**
     * 
     */
    private SanzioneService sanzioni;

    /**
     * UC17, PRE.1, PRE.2
     * @param utenteId 
     * @param copiaId 
     * @return
     */
    public Prestito registraPrestito(Long utenteId, Long copiaId) {
        // TODO implement here
        return null;
    }

    /**
     * UC07, PRE.3
     * @param prestitoId 
     * @param richiedente
     */
    public void rinnovaPrestito(Long prestitoId, UtenteRegistrato richiedente) {
        // TODO implement here
    }

    /**
     * UC18, PRE.4
     * @param prestitoId 
     * @param danneggiata 
     * @param importoDanno
     */
    public void registraRestituzione(Long prestitoId, boolean danneggiata, BigDecimal importoDanno) {
        // TODO implement here
    }

    /**
     * UC10
     * @param utenteId 
     * @return
     */
    public List<Prestito> getPrestiti(Long utenteId) {
        // TODO implement here
        return null;
    }

    /**
     * UC24, TMR.2
     * @param oggi 
     * @return
     */
    public int rilevaPrestitiScaduti(LocalDate oggi) {
        // TODO implement here
        return 0;
    }

}