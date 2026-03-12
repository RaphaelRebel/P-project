package domain;

import java.sql.Date;
import java.util.List;
import java.util.List;

public class Reiziger{
    private int id = 0;
    private String voorletters = "";
    private String tussenvoegsel = "";
    private String achternaam = "";
    private Date geboortedatum;
    private Adres adres;
    private List<OvChipkaart> ovChipkaart;

    public Reiziger() {}

    public int getReizigerId() {
        return id;
    }

    public void setReizigerId(int reizigerId) {
        this.id = reizigerId;
    }

    public String getVoorletters() {
        return voorletters;
    }

    public void setVoorletters(String voorletters) {
        this.voorletters = voorletters;
    }

    public String getTussenvoegsel() {

        return this.tussenvoegsel;
    }

    public void setTussenvoegsel(String tussenvoegsel) {
        this.tussenvoegsel = tussenvoegsel;
    }

    public String getAchternaam() {

        return achternaam;
    }

    public void setAchternaam(String achternaam) {
        this.achternaam = achternaam;
    }

    public String toString() {
        StringBuilder s = new StringBuilder();
        s.append("Reiziger \n");
        s.append("reiziger_id: ").append(this.getReizigerId()).append('\n');
        s.append("voorletters: ").append(this.getVoorletters()).append('\n');
        s.append("tussenvoegsel: ").append(this.getTussenvoegsel()).append('\n');
        s.append("achternaam: ").append(this.getAchternaam()).append('\n');
        s.append("geboortedatum: ").append(this.getGeboortedatum());

        if(this.adres != null){
            s.append("\n");
            s.append(this.adres.toString());
        } else{
            s.append("\nGeen adres beschikbaar");
        }

        if(this.ovChipkaart != null){
            for(OvChipkaart kaart : this.ovChipkaart){
                s.append("\n");
                s.append(kaart.toString());
            }
        } else {
            s.append("\nGeen ov-chipkaart beschikbaar");
        }

        return String.format("%s", s);
    }



    public Date getGeboortedatum() {
        return geboortedatum;
    }

    public void setGeboortedatum(Date geboortedatum) {
        this.geboortedatum = geboortedatum;
    }

    public Adres getAdres() {
        return adres;
    }

    public void setAdres(Adres adres) {
        this.adres = adres;
    }

    public List<OvChipkaart> getOvChipkaart() {
        return ovChipkaart;
    }

    public void setOvChipkaart(List<OvChipkaart> ovChipkaart) {
        this.ovChipkaart = ovChipkaart;
    }
}
