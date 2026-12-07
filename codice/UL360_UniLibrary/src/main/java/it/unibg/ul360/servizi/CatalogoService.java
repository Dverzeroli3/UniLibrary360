package it.unibg.ul360.servizi;

import it.unibg.ul360.dominio.Copia;
import it.unibg.ul360.dominio.CriteriRicerca;
import it.unibg.ul360.dominio.StatoCopia;
import it.unibg.ul360.dominio.Volume;
import it.unibg.ul360.persistenza.CopiaRepository;
import it.unibg.ul360.persistenza.VolumeRepository;
import java.util.List;

/**
 * UC02-UC04, UC13, UC14.
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class CatalogoService {

    private VolumeRepository volumi;

    private CopiaRepository copie;

    private PrenotazioneService prenotazioni;

    /** UC02 */
    public List<Volume> cerca(CriteriRicerca criteri) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    /** UC03, UC04 */
    public Volume getVolume(Long id) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    /** UC13, CAT.3 */
    public void salvaVolume(Volume volume) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    /** UC13, CAT.4 */
    public void rimuoviVolume(Long volumeId) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    /** UC14, COP.1, COP.3 */
    public Copia aggiungiCopia(Long volumeId, String numeroInventario, String collocazione) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    /** UC14, COP.2 */
    public void cambiaStatoCopia(Long copiaId, StatoCopia nuovoStato) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    /** UC14, COP.4 */
    public void dismettiCopia(Long copiaId) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }
}
