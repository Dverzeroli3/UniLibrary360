package unibg.ul360.servizi;

import java.util.*;

/**
 * UC02-UC04, UC13, UC14.
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class CatalogoService {

    /**
     * Default constructor
     */
    public CatalogoService() {
    }

    /**
     * 
     */
    private VolumeRepository volumi;

    /**
     * 
     */
    private CopiaRepository copie;

    /**
     * 
     */
    private PrenotazioneService prenotazioni;

    /**
     * UC02
     * @param criteri 
     * @return
     */
    public List<Volume> cerca(CriteriRicerca criteri) {
        // TODO implement here
        return null;
    }

    /**
     * UC03, UC04
     * @param id 
     * @return
     */
    public Volume getVolume(Long id) {
        // TODO implement here
        return null;
    }

    /**
     * UC13, CAT.3
     * @param volume
     */
    public void salvaVolume(Volume volume) {
        // TODO implement here
    }

    /**
     * UC13, CAT.4
     * @param volumeId
     */
    public void rimuoviVolume(Long volumeId) {
        // TODO implement here
    }

    /**
     * UC14, COP.1, COP.3
     * @param volumeId 
     * @param numeroInventario 
     * @param collocazione 
     * @return
     */
    public Copia aggiungiCopia(Long volumeId, String numeroInventario, String collocazione) {
        // TODO implement here
        return null;
    }

    /**
     * UC14, COP.2
     * @param copiaId 
     * @param nuovoStato
     */
    public void cambiaStatoCopia(Long copiaId, StatoCopia nuovoStato) {
        // TODO implement here
    }

    /**
     * UC14, COP.4
     * @param copiaId
     */
    public void dismettiCopia(Long copiaId) {
        // TODO implement here
    }

}