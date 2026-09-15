import java.util.Scanner;

public class Tehtava1 {
    public static void main(String[] args) {
        Scanner lukija = new Scanner(System.in);

        System.out.print("Anna merkkijono 1: ");
        String s1 = lukija.nextLine();

        System.out.print("Anna merkkijono 2: ");
        String s2 = lukija.nextLine();

        System.out.print("Anna merkkijono 3: ");
        String s3 = lukija.nextLine();

        lukija.close();

        String middle;

        // Compare lengths
        if ((s1.length() <= s2.length() && s1.length() >= s3.length()) ||
            (s1.length() >= s2.length() && s1.length() <= s3.length())) {
            middle = s1;
        } else if ((s2.length() <= s1.length() && s2.length() >= s3.length()) ||
                   (s2.length() >= s1.length() && s2.length() <= s3.length())) {
            middle = s2;
        } else {
            middle = s3;
        }

        System.out.println("Pituusjärjestyksessä keskimmäinen: " + middle);
    }
}
