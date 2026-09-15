import java.util.Scanner;

public class Tehtava3 {
    public static void main(String[] args) {
        Scanner lukija = new Scanner(System.in);

        System.out.print("Anna A: ");
        String A = lukija.nextLine();

        System.out.print("Anna B: ");
        String B = lukija.nextLine();

        lukija.close();

        int eka = A.indexOf(B);
        int toka = A.indexOf(B, eka + B.length());

        System.out.println("Toisen esiintymän indeksi: " + toka);
    }
}
