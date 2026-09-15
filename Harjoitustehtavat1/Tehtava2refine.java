import java.util.Scanner;
import java.util.Locale;

public class Tehtava2refine {
    public static void main(String[] args) {
        Scanner lukija = new Scanner(System.in).useLocale(Locale.US);

        System.out.print("Anna luku 1: ");
        double a = lukija.nextDouble();

        System.out.print("Anna luku 2: ");
        double b = lukija.nextDouble();

        System.out.print("Anna luku 3: ");
        double c = lukija.nextDouble();

        lukija.close();

        double keskiarvo = (a + b + c) / 3.0;
        System.out.println("Keskiarvo: " + keskiarvo);
    }
}

