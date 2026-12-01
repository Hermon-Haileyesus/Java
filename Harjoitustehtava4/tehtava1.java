package Harjoitustehtava4;

public class tehtava1 {
    public static void pyorista(double[] t) {
    for (int i = 0; i < t.length; i++) {
        long pyoristetty = Math.round(t[i]);
        System.out.println(pyoristetty);
    }
}

}
