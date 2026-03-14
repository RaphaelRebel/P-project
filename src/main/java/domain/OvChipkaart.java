package domain;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.Date;
import java.util.List;

public class OvChipkaart {

    private int kaart_nummer;
    private Date geldig_tot;
    private BigInteger klasse;
    private BigDecimal saldo;
    private Reiziger reiziger;
    private List<Product> producten;

    public int getKaartNummer() {
        return this.kaart_nummer;
    }

    public void setKaartNummer(int kaartNummer) {
        this.kaart_nummer = kaartNummer;
    }

    public Date getGeldigTot() {
        return this.geldig_tot;
    }

    public void setGeldigTot(Date geldigTot) {
        this.geldig_tot = geldigTot;
    }

    public BigInteger getKlasse() {
        return this.klasse;
    }

    public void setKlasse(BigInteger klasse) {
        this.klasse = klasse;
    }

    public BigDecimal getSaldo() {
        return this.saldo;
    }

    public void setSaldo(BigDecimal saldo) {
        this.saldo = saldo;
    }

    public Reiziger getReiziger() {
        return this.reiziger;
    }

    public void setReiziger(Reiziger reiziger) {
        this.reiziger = reiziger;
    }

    public List<Product> getProducten() {
        return this.producten;
    }

    public void setProducten(List<Product> producten) {
        this.producten = producten;
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();
        s.append("OvChipkaart: \n");
        s.append("geldig_tot: ").append(this.geldig_tot).append("\n");
        s.append("klasse: ").append(this.klasse).append("\n");
        s.append("saldo: ").append(this.saldo).append("\n");

        if(this.getReiziger() != null){
            s.append("reiziger_id: ").append(this.getReiziger().getReizigerId());
        }

        if(this.producten != null){
            s.append("Producten: \n");
            for(Product product : this.producten){
                s.append("product: ").append(product.toString());
            }
        }

        return String.format("%s", s);
    }
}
