package unibg.ul360.servizi;

import java.util.*;

/**
 * UC12, UC20-UC23.
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class SanzioneService {

    /**
     * Default constructor
     */
    public SanzioneService() {
    }

    /**
     * 
     */
    private SanzioneRepository sanzioni;

    /**
     * 
     */
    private Configurazione config;

    /**
     * UC21, SAN.2
     * @param prestito 
     * @param dataRestituzione 
     * @return
     */
    public Sanzione applicaSanzioneRitardo(Prestito prestito, LocalDate dataRestituzione) {
        // TODO implement here
        return null;
    }

    /**
     * UC22, SAN.3
     * @param prestito 
     * @param importo 
     * @return
     */
    public Sanzione applicaSanzioneDanneggiamento(Prestito prestito, BigDecimal importo) {
        // TODO implement here
        return null;
    }

    /**
     * UC23, SAN.4
     * @param sanzioneId
     */
    public void registraPagamento(Long sanzioneId) {
        // TODO implement here
    }

    /**
     * UC12
     * @param utenteId 
     * @return
     */
    public List<Sanzione> getSanzioni(Long utenteId) {
        // TODO implement here
        return null;
    }

    /**
     * SAN.2
     * @param giorniRitardo 
     * @return
     */
    public BigDecimal calcolaImportoRitardo(int giorniRitardo) {
        // TODO implement here
        return null;
    }

}