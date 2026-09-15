import java.util.Scanner;
import java.util.HashSet;

public class Tehtava4 {
    public static void main(String[] args) {
        Scanner lukija = new Scanner(System.in);

        System.out.print("Anna eka jono: ");
        String A = lukija.nextLine();

        System.out.print("Anna toka jono: ");
        String B = lukija.nextLine();

        lukija.close();

        HashSet<Character> setA = new HashSet<>();
        HashSet<Character> setB = new HashSet<>();

        for (char c : A.toCharArray()) setA.add(c);
        for (char c : B.toCharArray()) setB.add(c);

        StringBuilder tulos = new StringBuilder();

        for (char c : setA) {
            if (!setB.contains(c)) tulos.append(c);
        }

        for (char c : setB) {
            if (!setA.contains(c)) tulos.append(c);
        }

        System.out.println(tulos.toString());
    }
}
