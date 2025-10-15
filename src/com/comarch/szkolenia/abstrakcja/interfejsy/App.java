package com.comarch.szkolenia.abstrakcja.interfejsy;

public class App {
    public static void main(String[] args) {
        Interfejs obiekt = new KlasaKolegi();

        String s = obiekt.z();
        obiekt.y(s);
        System.out.println(obiekt.x(4, 5));

        obiekt.metodaDomyslna();

        System.out.println(Interfejs.pole);
        System.out.println(KlasaKolegi.pole);

        System.out.println(Constants.COS);
        System.out.println(Constants.PI);

        System.out.println(Constants2.PI);
        System.out.println(Constants2.HELLO);

        //Constants2 c = new Constants2();
    }
}
