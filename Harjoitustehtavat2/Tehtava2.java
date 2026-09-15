import java.util.Scanner;

public class Tehtava2 {
    public static void main(String[] args) {
        Scanner lukija = new Scanner(System.in);

        System.out.print("Anna kokonaisluvun: ");
        int luku = lukija.nextInt();
        lukija.close();
        int kertoma = 1;
        for (int i = 1; i <= luku; i++) {
            kertoma*= i;
            
        }
          System.out.println("Kertoma: " + kertoma);
    }
}