package Harjoitustehtavat3;

public class Tehtava1 {
    
public static boolean onkoPalindromi(String mjono) {
    int i = 0;
    int j = mjono.length() - 1;

    while (i < j) {
        if (mjono.charAt(i) != mjono.charAt(j)) {
            return false;
        }
        i++;
        j--;
    }
    return true;
}}
