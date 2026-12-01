package Harjoitustehtavat5;

public class Elokuva {
    
    private String nimi;
    private String genre;
    private int kesto;
    private int ikaraja;

    public Elokuva(String nimi, String genre, int kesto, int ikaraja) {
        this.nimi = nimi;
        this.genre = genre;
        this.kesto = kesto;
        this.ikaraja = ikaraja;
    }

    public String getNimi() {
        return nimi;
    }

    public String getGenre() {
        return genre;
    }

    public int getKesto() {
        return kesto;
    }

    public int getIkaraja() {
        return ikaraja;
    }

    public void setNimi(String nimi) {
        this.nimi = nimi;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setKesto(int kesto) {
        this.kesto = kesto;
    }

    public void setIkaraja(int ikaraja) {
        this.ikaraja = ikaraja;
    }

    public String toString() {
        return nimi + " (" + genre + ", " + kesto + " min, ikäraja " + ikaraja + ")";
    }


}
