import java.util.Scanner;

public class Tehtava5 {
    public static void main(String[] args) {
        Scanner lukija = new Scanner(System.in);

        System.out.print("Anna luku 1: ");
        double eka = lukija.nextDouble();

        System.out.print("Anna luku 2: ");
        double toka = lukija.nextDouble();

        System.out.print("Anna luku 3: ");
        double kolams = lukija.nextDouble();

        lukija.close();

        double keskiarvo = (eka + toka + kolams) / 3.0;
        System.out.println("Keskiarvo: " + keskiarvo);
    }
}
