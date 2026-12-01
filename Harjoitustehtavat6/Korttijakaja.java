package Harjoitustehtavat6;

public class Korttijakaja {
     public static Korttipakka annaPakka() {
        return new Korttipakka();
    }

    public static boolean onkoPakassa(
            Korttipakka pakka,
            Pelikortti kortti) {

        for (Pelikortti k : pakka.getKortit()) {

            if (k.getMaa().equals(kortti.getMaa())
                    && k.getArvo() == kortti.getArvo()) {

                return true;
            }
        }

        return false;
    }

    public static boolean vertaaPakkoja(
            Korttipakka pakka1,
            Korttipakka pakka2) {

        Pelikortti[] kortit1 = pakka1.getKortit();
        Pelikortti[] kortit2 = pakka2.getKortit();

        for (int i = 0; i < kortit1.length; i++) {

            if (!kortit1[i].getMaa()
                    .equals(kortit2[i].getMaa())
                    || kortit1[i].getArvo()
                    != kortit2[i].getArvo()) {

                return false;
            }
        }

        return true;
    }
}
