package Test;

// Import all classes from the other folder
import Harjoitustehtavat3.Tehtava1;
import Harjoitustehtavat3.Tehtava2;
import Harjoitustehtavat3.Tehtava3;
import Harjoitustehtavat3.Tehtava4;

public class testHarjoitustehtava3 {

    public static void main(String[] args) {

        // Test Tehtava1
        System.out.println(Tehtava1.onkoPalindromi("abba"));
        System.out.println(Tehtava1.onkoPalindromi("heippa"));

        // Test Tehtava2
        System.out.println(Tehtava2.pyj(4, 6));
        System.out.println(Tehtava2.pyj(10, 15));

        // Test Tehtava3
        System.out.println(Tehtava3.poistaPerakkaiset("aabbcc"));
        System.out.println(Tehtava3.poistaPerakkaiset("aaabbbbccdd"));

        // Test Tehtava4 overloads
        System.out.println(Tehtava4.onkoPalindromi(12321));
        System.out.println(Tehtava4.onkoPalindromi(10.01));
    }
}
