import java.util.Scanner;

public class Tehtava1 {
    public static void main(String[] args) {
        Scanner lukija = new Scanner(System.in);

        System.out.print("Anna etunimesi: ");
        String etunimi = lukija.nextLine();

        System.out.print("Anna sukunimesi: ");
        String sukunimi = lukija.nextLine();

        lukija.close();

        System.out.println("Terve! Nimesi on siis " + sukunimi + ", " + etunimi + ".");
    }
}
