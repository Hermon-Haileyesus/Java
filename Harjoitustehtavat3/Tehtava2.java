package Harjoitustehtavat3;

public class Tehtava2 {
    public static int pyj(int x, int y) {
    int suurempi = Math.max(x, y);

    while (true) {
        if (suurempi % x == 0 && suurempi % y == 0) {
            return suurempi;
        }
        suurempi++;
    }
}

}
