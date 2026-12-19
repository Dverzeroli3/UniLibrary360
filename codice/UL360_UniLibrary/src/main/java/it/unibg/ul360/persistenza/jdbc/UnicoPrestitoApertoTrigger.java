package it.unibg.ul360.persistenza.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.h2.tools.TriggerAdapter;

/**
 * Trigger H2 su PRESTITO: al massimo un prestito aperto per copia (PRE.1).
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class UnicoPrestitoApertoTrigger extends TriggerAdapter {

    public static final String SQLSTATE_VINCOLO = "45000";

    private static final String SQL_CONTA_APERTI =
            "SELECT COUNT(*) FROM PRESTITO WHERE COPIA_ID = ? "
            + "AND STATO IN ('IN_CORSO', 'SCADUTO') AND ID <> ?";

    @Override
    public void fire(Connection conn, ResultSet oldRow, ResultSet newRow) throws SQLException {
        String stato = newRow.getString("STATO");
        if (!"IN_CORSO".equals(stato) && !"SCADUTO".equals(stato)) {
            return;
        }
        long copiaId = newRow.getLong("COPIA_ID");
        long id = newRow.getLong("ID"); // 0 in INSERT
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
