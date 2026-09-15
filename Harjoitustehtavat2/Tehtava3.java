import java.util.Scanner;

public class Tehtava3 {
    public static void main(String[] args) {
        Scanner lukija = new Scanner(System.in);

        System.out.print("Anna merkkijono A: ");
        String A = lukija.nextLine();

        System.out.print("Anna merkkijono B: ");
        String B = lukija.nextLine();

        lukija.close();

        int count = 0;
        int index = 0;

        while ((index = A.indexOf(B, index)) != -1) {
            count++;
            index += B.length(); 
        }

        System.out.println("Lukumäärä: " + count);
    }
}
