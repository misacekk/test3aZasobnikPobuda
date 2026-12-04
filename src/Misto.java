public class Misto {
    private String nazev;
    private String kontinent;
    private int predpokladanaDelkaPobytu;

    public Misto(String nazev, String kontinent, int predpokladanaDelkaPobytu) {
        this.nazev = nazev;
        this.kontinent = kontinent;
        this.predpokladanaDelkaPobytu = predpokladanaDelkaPobytu;
    }

    public String getNazev() {
        return nazev;
    }

    public String getKontinent() {
        return kontinent;
    }

    public int getPredpokladanaDelkaPobytu() {
        return predpokladanaDelkaPobytu;
    }

    public void setNazev(String nazev) {
        this.nazev = nazev;
    }

    public void setKontinent(String kontinent) {
        this.kontinent = kontinent;
    }

    public void setPredpokladanaDelkaPobytu(int predpokladanaDelkaPobytu) {
        this.predpokladanaDelkaPobytu = predpokladanaDelkaPobytu;
    }

    @Override
    public String toString() {
        return "Název= "+nazev+" | Kontinent= "+kontinent+" | Předpokládaná délka pobytu= "+predpokladanaDelkaPobytu;
    }
}
