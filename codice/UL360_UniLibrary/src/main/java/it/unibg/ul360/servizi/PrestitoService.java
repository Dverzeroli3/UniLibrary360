package it.unibg.ul360.servizi;

import it.unibg.ul360.dominio.Prestito;
import it.unibg.ul360.dominio.UtenteRegistrato;
import it.unibg.ul360.persistenza.CopiaRepository;
import it.unibg.ul360.persistenza.PrestitoRepository;
import it.unibg.ul360.persistenza.UtenteRepository;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * UC07, UC10, UC17, UC18, UC24.
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class PrestitoService {

    private PrestitoRepository prestiti;

    private CopiaRepository copie;

    private UtenteRepository utenti;

    private PrenotazioneService prenotazioni;

    private SanzioneService sanzioni;

    /** UC17, PRE.1, PRE.2 */
    public Prestito registraPrestito(Long utenteId, Long copiaId) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    /** UC07, PRE.3 */
    public void rinnovaPrestito(Long prestitoId, UtenteRegistrato richiedente) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    /** UC18, PRE.4 */
    public void registraRestituzione(Long prestitoId, boolean danneggiata, BigDecimal importoDanno) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    /** UC10 */
    public List<Prestito> getPrestiti(Long utenteId) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    /** UC24, TMR.2 */
    public int rilevaPrestitiScaduti(LocalDate oggi) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }
}
