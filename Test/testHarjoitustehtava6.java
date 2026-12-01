package Test;

import Harjoitustehtavat5.Elokuva;
import Harjoitustehtavat6.Korttijakaja;
import Harjoitustehtavat6.Korttipakka;
import Harjoitustehtavat6.Merkkijonoapuri;
import Harjoitustehtavat6.Ohjelmatiedot;

public class testHarjoitustehtava6 {
    public static void main(String[] args) {

        Korttipakka pakka1 = Korttijakaja.annaPakka();
        Korttipakka pakka2 = Korttijakaja.annaPakka();

        System.out.println(
                Korttijakaja.vertaaPakkoja(
                        pakka1, pakka2));

        pakka2.sekoita();

        System.out.println(
                Korttijakaja.vertaaPakkoja(
                        pakka1, pakka2));
        System.out.println(
            Merkkijonoapuri.isoAlkukirjain("java")
        );

        System.out.println(
            Merkkijonoapuri.laskeMerkit("bananani", 'a')
        );
         Elokuva[] elokuvat = {
            new Elokuva("Titanic", "Draama", 194, 12),
            new Elokuva("Inception", "Sci-Fi", 148, 12),
            new Elokuva("Toy Story", "Animaatio", 81, 7)
        };

        Ohjelmatiedot ohjelmat =
                new Ohjelmatiedot(
                        "MTV3",
                        "10.11.2026",
                        elokuvat);

        System.out.println(ohjelmat);
    
    }
}
