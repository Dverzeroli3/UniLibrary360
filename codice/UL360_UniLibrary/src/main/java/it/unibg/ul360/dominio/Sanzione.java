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

    private UtenteRegistrato utente;

    private Prestito prestito;

    /** SAN.4 */
    public void registraPagamento(LocalDate data) {
        throw new UnsupportedOperationException("Da implementare");
    }

    public boolean isDaPagare() {
        throw new UnsupportedOperationException("Da implementare");
    }
}
