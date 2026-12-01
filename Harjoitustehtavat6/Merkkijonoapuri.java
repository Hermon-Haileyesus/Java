package Harjoitustehtavat6;

public class Merkkijonoapuri {
    public static String isoAlkukirjain(String mjono) {
        if (mjono == null || mjono.length() == 0) {
            return mjono;
        }

        return Character.toUpperCase(mjono.charAt(0))
                + mjono.substring(1);
    }

    public static int laskeMerkit(String mjono, char merkki) {
        int lkm = 0;

        for (int i = 0; i < mjono.length(); i++) {
            if (mjono.charAt(i) == merkki) {
                lkm++;
            }
        }

        return lkm;
    }
}
