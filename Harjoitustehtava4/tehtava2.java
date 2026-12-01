package Harjoitustehtava4;
import java.util.Random;

public class tehtava2 {
  

public static int[] poimiSatunnaiset(int[] taulukko, int maara) {
    Random rnd = new Random();
    int[] uusi = new int[maara];

    for (int i = 0; i < maara; i++) {
        int satunnaIndex = rnd.nextInt(taulukko.length);
        uusi[i] = taulukko[satunnaIndex];
    }

    return uusi;
}

}
