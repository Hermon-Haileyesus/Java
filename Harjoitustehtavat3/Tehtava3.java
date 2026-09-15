package Harjoitustehtavat3;

public class Tehtava3 {
    public static String poistaPerakkaiset(String mjono) {
    if (mjono.length() == 0) return "";

    StringBuilder tulos = new StringBuilder();
    tulos.append(mjono.charAt(0));

    for (int i = 1; i < mjono.length(); i++) {
        if (mjono.charAt(i) != mjono.charAt(i - 1)) {
            tulos.append(mjono.charAt(i));
        }
    }
    return tulos.toString();
}

}
