package Harjoitustehtavat6;

public class Pelikortti {
    private String maa;
    private int arvo;

    public Pelikortti(String maa, int arvo) {
        this.maa = maa;
        this.arvo = arvo;
    }

    public String getMaa() {
        return maa;
    }

    public int getArvo() {
        return arvo;
    }

    public void setMaa(String maa) {
        this.maa = maa;
    }

    public void setArvo(int arvo) {
        this.arvo = arvo;
    }

    @Override
    public String toString() {

        String teksti;

        switch (arvo) {
            case 1:
                teksti = "ässä";
                break;
            case 11:
                teksti = "jätkä";
                break;
            case 12:
                teksti = "kuningatar";
                break;
            case 13:
                teksti = "kuningas";
                break;
            default:
                teksti = String.valueOf(arvo);
        }

        return maa + " " + teksti;
    }
}
