package domain;

public class Adres {

    private int adresId;
    private String postcode;
    private String huisnummer;
    private String straat;
    private String woonplaats;

    private Reiziger reiziger;

    public int getAdresId() {
        return this.adresId;
    }

    public void setAdresId(int adresId) {
        this.adresId = adresId;
    }

    public String getPostcode() {
        return this.postcode;
    }

    public void setPostcode(String postcode) {
        this.postcode = postcode;
    }

    public String getHuisnummer() {

        return this.huisnummer;
    }

    public void setHuisnummer(String huisnummer) {
        this.huisnummer = huisnummer;
    }

    public String getStraat() {
        return this.straat;
    }

    public void setStraat(String straat) {
        this.straat = straat;
    }

    public String getWoonplaats() {
        return this.woonplaats;
    }

    public void setWoonplaats(String woonplaats) {
        this.woonplaats = woonplaats;
    }

    public Reiziger getReiziger() {
        return this.reiziger;
    }

    public void setReiziger(Reiziger reiziger) {
        this.reiziger = reiziger;
    }

    public String toString() {
        StringBuilder s = new StringBuilder();
        s.append("Adres: \n");
        s.append("adres_id: ").append(this.getAdresId()).append('\n');
        s.append("postcode: ").append(this.getPostcode()).append('\n');
        s.append("huisnummer: ").append(this.getHuisnummer()).append('\n');
        s.append("straat: ").append(this.getStraat()).append('\n');
        s.append("woonplaats: ").append(this.getWoonplaats()).append("\n");

        if(this.getReiziger() != null){
            s.append("reiziger_id: ").append(this.getReiziger().getReizigerId());
        }

        return String.format("%s", s);
    }
}
