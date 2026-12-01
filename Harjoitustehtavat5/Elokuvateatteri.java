package Harjoitustehtavat5;

public class Elokuvateatteri {

    private String nimi;
    private int salienLkm;
    private int paikkojaSalissa;
    private Elokuva[] ohjelmisto;

    public Elokuvateatteri(String nimi) {
        this.nimi = nimi;
        this.salienLkm = 3;
        this.paikkojaSalissa = 100;
        this.ohjelmisto = new Elokuva[10];
    }

    public Elokuvateatteri(String nimi, int salienLkm, int paikkojaSalissa, Elokuva[] ohjelmisto) {
        this.nimi = nimi;
        this.salienLkm = salienLkm;
        this.paikkojaSalissa = paikkojaSalissa;
        this.ohjelmisto = ohjelmisto;
    }

    public String getNimi() {
        return nimi;
    }

    public int getSalienLkm() {
        return salienLkm;
    }

    public int getPaikkojaSalissa() {
        return paikkojaSalissa;
    }

    public Elokuva[] getOhjelmisto() {
        return ohjelmisto;
    }

    public void setNimi(String nimi) {
        this.nimi = nimi;
    }

    public void setSalienLkm(int salienLkm) {
        this.salienLkm = salienLkm;
    }

    public void setPaikkojaSalissa(int paikkojaSalissa) {
        this.paikkojaSalissa = paikkojaSalissa;
    }

    public void setOhjelmisto(Elokuva[] ohjelmisto) {
        this.ohjelmisto = ohjelmisto;
    }

    // -----------------------------
    // TEHTÄVÄ 4 METHODS
    // -----------------------------

    public void lisaaOhjelmistoon(Elokuva e) {
        for (int i = 0; i < ohjelmisto.length; i++) {
            if (ohjelmisto[i] == null) {
                ohjelmisto[i] = e;
                return;
            }
        }
        System.out.println("Ohjelmisto on täynnä!");
    }

    public void poistaOhjelmistosta(Elokuva e) {
        for (int i = 0; i < ohjelmisto.length; i++) {
            if (ohjelmisto[i] != null && ohjelmisto[i].getNimi().equals(e.getNimi())) {
                ohjelmisto[i] = null;
                return;
            }
        }
        System.out.println("Elokuvaa ei löytynyt ohjelmistosta.");
    }

    public void tulostaOhjelmisto() {
        System.out.println("Ohjelmisto:");
        for (Elokuva e : ohjelmisto) {
            if (e != null) {
                System.out.println(" - " + e);
            }
        }
    }
}
