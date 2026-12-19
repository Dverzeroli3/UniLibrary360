package it.unibg.ul360.persistenza.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.h2.tools.TriggerAdapter;

/**
 * Trigger H2 sulla tabella PRESTITO (BEFORE INSERT, UPDATE).
 * <p>
 * Garantisce il vincolo 1 del Class Diagram: una copia ha al più un prestito
 * aperto, cioè IN_CORSO o SCADUTO. Il vincolo dipende dallo stato, quindi non
 * si può esprimere con un UNIQUE. {@code PrestitoService.registraPrestito()}
 * controlla già lo stato della copia (PRE.1): il trigger è una rete di
 * sicurezza contro errori nei servizi o modifiche manuali dalla console H2.
 * <p>
 * Registrato in {@code db/schema.sql} come TRG_PRESTITO_UNICO_APERTO.
 * H2 crea un'istanza per ogni trigger e chiama {@link #fire} per ogni riga.
 *
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class UnicoPrestitoApertoTrigger extends TriggerAdapter {

    /** SQLSTATE dei vincoli violati dai trigger di UniLibrary360. */
    public static final String SQLSTATE_VINCOLO = "45000";

    private static final String SQL_CONTA_APERTI =
            "SELECT COUNT(*) FROM PRESTITO WHERE COPIA_ID = ? "
            + "AND STATO IN ('IN_CORSO', 'SCADUTO') AND ID <> ?";

    @Override
    public void fire(Connection conn, ResultSet oldRow, ResultSet newRow) throws SQLException {
        String stato = newRow.getString("STATO");
        if (!"IN_CORSO".equals(stato) && !"SCADUTO".equals(stato)) {
            return; // un prestito CHIUSO non conta
        }
        long copiaId = newRow.getLong("COPIA_ID");
        long id = newRow.getLong("ID"); // 0 se H2 non ha ancora assegnato l'id
        try (PreparedStatement ps = conn.prepareStatement(SQL_CONTA_APERTI)) {
            ps.setLong(1, copiaId);
            ps.setLong(2, id);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                if (rs.getInt(1) > 0) {
                    throw new SQLException("La copia " + copiaId
                            + " ha già un prestito aperto (vincolo 1 del Class Diagram, PRE.1)",
                            SQLSTATE_VINCOLO);
                }
            }
        }
    }
}
