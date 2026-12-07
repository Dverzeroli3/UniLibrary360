package it.unibg.ul360.persistenza;

import it.unibg.ul360.dominio.Sanzione;
import java.util.List;

/**
 * SanzioneRepository
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public interface SanzioneRepository {

    void salva(Sanzione sanzione);

    Sanzione trovaPerId(Long id);

    List<Sanzione> trovaPerUtente(Long utenteId);
}
