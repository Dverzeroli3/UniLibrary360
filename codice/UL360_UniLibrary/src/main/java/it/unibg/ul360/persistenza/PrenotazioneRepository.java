package it.unibg.ul360.persistenza;

import it.unibg.ul360.dominio.Prenotazione;
import java.time.LocalDate;
import java.util.List;

/**
 * PrenotazioneRepository
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public interface PrenotazioneRepository {

    void salva(Prenotazione prenotazione);

    Prenotazione trovaPerId(Long id);

    List<Prenotazione> trovaCodaPerVolume(Long volumeId);

    List<Prenotazione> trovaAssegnateConTermineScaduto(LocalDate oggi);
}
