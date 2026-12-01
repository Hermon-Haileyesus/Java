package Test;
import Harjoitustehtava4.tehtava1;
import Harjoitustehtava4.tehtava2;
import Harjoitustehtava4.tehtava3;
import Harjoitustehtava4.tehtava4;

public class testHarjoitustehtava4 {
    public static void main(String[] args) {
        
    double[] d = {1.2, 3.7, 5.5};
    tehtava1.pyorista(d);

    int[] luvut = {10, 20, 30, 40, 50};
    int[] satunnaiset = tehtava2.poimiSatunnaiset(luvut, 3);
    for (int x : satunnaiset) System.out.println(x);

    tehtava3.kps();

    int[] s = {1, 2, 3, 4, 5};
    tehtava4.sekoita(s);
    for (int x : s) System.out.println(x);
}
}
