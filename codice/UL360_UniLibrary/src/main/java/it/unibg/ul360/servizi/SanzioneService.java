package it.unibg.ul360.servizi;

import it.unibg.ul360.config.Configurazione;
import it.unibg.ul360.dominio.Prestito;
import it.unibg.ul360.dominio.Sanzione;
import it.unibg.ul360.persistenza.SanzioneRepository;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * UC12, UC20-UC23.
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class SanzioneService {

    private SanzioneRepository sanzioni;

    private Configurazione config;

    /** UC21, SAN.2 */
    public Sanzione applicaSanzioneRitardo(Prestito prestito, LocalDate dataRestituzione) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    /** UC22, SAN.3 */
    public Sanzione applicaSanzioneDanneggiamento(Prestito prestito, BigDecimal importo) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    /** UC23, SAN.4 */
    public void registraPagamento(Long sanzioneId) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    /** UC12 */
    public List<Sanzione> getSanzioni(Long utenteId) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    /** SAN.2 */
    public BigDecimal calcolaImportoRitardo(int giorniRitardo) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }
}
