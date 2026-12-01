package Harjoitustehtava4;
import java.util.Random;
public class tehtava4 {
  

public static void sekoita(int[] t) {
    Random rnd = new Random();

    for (int i = t.length - 1; i > 0; i--) {
        int j = rnd.nextInt(i + 1);

        int temp = t[i];
        t[i] = t[j];
        t[j] = temp;
    }
}

}
