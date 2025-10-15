package com.comarch.szkolenia.abstrakcja.interfejsy;

public class KlasaKolegi implements Interfejs {
    final static int pole = 10;

    public void cos() {
        System.out.println("cos");
    }

    @Override
    public int x(int a, int b) {
        return a + b;
    }

    @Override
    public void y(String s) {
        System.out.println(s);
    }

    @Override
    public String z() {
        return "ABC";
    }

    /*public void k1() {
        System.out.println("K1 z klasy kolegi");
    }*/
}
