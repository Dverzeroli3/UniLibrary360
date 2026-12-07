package it.unibg.ul360.dominio;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * UC20-UC23.
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class Sanzione {

    private Long id;

    private TipoSanzione tipo;

    private BigDecimal importo;

    private LocalDate dataEmissione;

    private LocalDate dataPagamento;

    private StatoSanzione stato;

    /** associazione "riceve" (1) */
    private UtenteRegistrato utente;

    /** associazione "generata da" (1) */
    private Prestito prestito;

    /** SAN.4 */
    public void registraPagamento(LocalDate data) {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }

    public boolean isDaPagare() {
        // TODO M4
        throw new UnsupportedOperationException("Da implementare");
    }
}
