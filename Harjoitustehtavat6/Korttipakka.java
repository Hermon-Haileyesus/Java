package Harjoitustehtavat6;

import java.util.Random;

public class Korttipakka {
    private Pelikortti[] kortit;

    public Korttipakka() {

        kortit = new Pelikortti[52];

        String[] maat = {
            "pata",
            "hertta",
            "ruutu",
            "risti"
        };

        int indeksi = 0;

        for (String maa : maat) {
            for (int arvo = 1; arvo <= 13; arvo++) {

                kortit[indeksi] =
                        new Pelikortti(maa, arvo);

                indeksi++;
            }
        }
    }

    public Pelikortti[] getKortit() {
        return kortit;
    }

    public void sekoita() {

        Random r = new Random();

        for (int i = 0; i < kortit.length; i++) {

            int j = r.nextInt(kortit.length);

            Pelikortti apu = kortit[i];
            kortit[i] = kortit[j];
            kortit[j] = apu;
        }}
}
