package it.unibg.ul360.persistenza.jdbc;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.h2.tools.TriggerAdapter;

/**
 * Trigger H2 su PRESTITO e SANZIONE: niente DELETE, niente UPDATE dopo CHIUSO/PAGATA (PRE.5, SAN.4).
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class StoricoProtettoTrigger extends TriggerAdapter {

    private String statoFinale;

    @Override
    public void init(Connection conn, String schemaName, String triggerName,
            String tableName, boolean before, int type) throws SQLException {
        super.init(conn, schemaName, triggerName, tableName, before, type);
        switch (tableName) {
            case "PRESTITO":
                statoFinale = "CHIUSO";
                break;
            case "SANZIONE":
                statoFinale = "PAGATA";
                break;
            default:
                throw new SQLException("StoricoProtettoTrigger non previsto sulla tabella " + tableName);
        }
    }

    @Override
    public void fire(Connection conn, ResultSet oldRow, ResultSet newRow) throws SQLException {
        long id = oldRow.getLong("ID");
        if (newRow == null) {
            throw new SQLException("Le righe di " + tableName
                    + " fanno parte dello storico e non si cancellano (id " + id + ")",
                    UnicoPrestitoApertoTrigger.SQLSTATE_VINCOLO);
        }
        if (statoFinale.equals(oldRow.getString("STATO"))) {
            throw new SQLException("Una riga di " + tableName + " nello stato " + statoFinale
                    + " non si modifica più (id " + id + ")",
                    UnicoPrestitoApertoTrigger.SQLSTATE_VINCOLO);
        }
    }
}
