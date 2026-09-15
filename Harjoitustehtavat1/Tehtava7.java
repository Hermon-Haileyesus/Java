import java.util.Scanner;

public class Tehtava7 {
    public static void main(String[] args) {
        Scanner lukija = new Scanner(System.in);

        System.out.print("Anna sähköpostiosoite muodossa etunimi.sukunimi@sposti.fi: ");
        String email = lukija.nextLine();

        lukija.close();

        int piste = email.indexOf('.');
        int at = email.indexOf('@');

        String etunimi = email.substring(0, piste);
        String sukunimi = email.substring(piste + 1, at);

        System.out.println(etunimi + " " + sukunimi);
    }
}

