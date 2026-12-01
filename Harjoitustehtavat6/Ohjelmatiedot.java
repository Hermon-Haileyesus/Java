package Harjoitustehtavat6;

import Harjoitustehtavat5.Elokuva;

public class Ohjelmatiedot {
     private String kanava;
    private String paivamaara;
    private Elokuva[] elokuvat;

    public Ohjelmatiedot(String kanava,
                         String paivamaara,
                         Elokuva[] elokuvat) {
        this.kanava = kanava;
        this.paivamaara = paivamaara;
        this.elokuvat = elokuvat;
    }

    public String getKanava() {
        return kanava;
    }

    public String getPaivamaara() {
        return paivamaara;
    }

    public Elokuva[] getElokuvat() {
        return elokuvat;
    }

    public void setKanava(String kanava) {
        this.kanava = kanava;
    }

    public void setPaivamaara(String paivamaara) {
        this.paivamaara = paivamaara;
    }

    public void setElokuvat(Elokuva[] elokuvat) {
        this.elokuvat = elokuvat;
    }

    @Override
    public String toString() {
        String tiedot = "Kanava: " + kanava +
                         "\nPäivämäärä: " + paivamaara +
                         "\nElokuvat:\n";

        for (Elokuva e : elokuvat) {
            tiedot += e + "\n";
        }

        return tiedot;
    }
}
