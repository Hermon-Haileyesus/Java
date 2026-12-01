package Harjoitustehtava4;
import java.util.Random;
import java.util.Scanner;
public class tehtava3 {


public static void kps() {
    Scanner sc = new Scanner(System.in);
    Random rnd = new Random();

    System.out.println("Valitse: kivi, paperi tai sakset");
    String kayttaja = sc.nextLine().toLowerCase();
    sc.close();
    String[] vaihtoehdot = {"kivi", "paperi", "sakset"};
    String kone = vaihtoehdot[rnd.nextInt(3)];

    System.out.println("Kone valitsi: " + kone);

    if (kayttaja.equals(kone)) {
        System.out.println("Tasapeli");
    } else if (
        (kayttaja.equals("kivi") && kone.equals("sakset")) ||
        (kayttaja.equals("sakset") && kone.equals("paperi")) ||
        (kayttaja.equals("paperi") && kone.equals("kivi"))
    ) {
        System.out.println("Voitit!");
    } else {
        System.out.println("Hävisit!");
    }
}

}
