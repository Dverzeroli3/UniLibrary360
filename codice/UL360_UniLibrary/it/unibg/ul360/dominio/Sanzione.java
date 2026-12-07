package unibg.ul360.dominio;

import java.util.*;

/**
 * UC20-UC23.
 * @author D. Verzeroli, L. Raineri, F. Raineri
 */
public class Sanzione {

    /**
     * Default constructor
     */
    public Sanzione() {
    }

    /**
     * 
     */
    private Long id;

    /**
     * 
     */
    private TipoSanzione tipo;

    /**
     * 
     */
    private BigDecimal importo;

    /**
     * 
     */
    private LocalDate dataEmissione;

    /**
     * 
     */
    private LocalDate dataPagamento;

    /**
     * 
     */
    private StatoSanzione stato;

    /**
     * SAN.4
     * @param data
     */
    public void registraPagamento(LocalDate data) {
        // TODO implement here
    }

    /**
     * @return
     */
    public boolean isDaPagare() {
        // TODO implement here
        return false;
    }

}