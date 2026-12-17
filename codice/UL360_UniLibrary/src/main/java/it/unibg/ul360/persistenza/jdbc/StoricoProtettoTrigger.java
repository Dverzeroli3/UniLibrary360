package it.unibg.ul360.persistenza.jdbc;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.h2.tools.TriggerAdapter;

/**
 * Trigger H2 sulle tabelle PRESTITO e SANZIONE (BEFORE UPDATE, DELETE).
 * <p>
 * Protegge lo storico:
 * <ul>
 * <li>una riga non si cancella mai (PRE.5: storico dei prestiti; SAN.1-SAN.4:
 * le sanzioni restano anche dopo il pagamento);</li>
 * <li>una riga nello stato finale non si modifica più: un prestito CHIUSO
 * (PRE.4) e una sanzione PAGATA (SAN.4).</li>
 * </ul>
 * Le transizioni verso lo stato finale (IN_CORSO/SCADUTO &rarr; CHIUSO,
 * DA_PAGARE &rarr; PAGATA) sono permesse. Lo stesso codice serve due tabelle:
 * lo stato finale si sceglie in {@link #init} in base al nome della tabella.
 * <p>
 * Registrato in {@code db/schema.sql} come TRG_PRESTITO_STORICO e
 * TRG_SANZIONE_STORICO.
 *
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
