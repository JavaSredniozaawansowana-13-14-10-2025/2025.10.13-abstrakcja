package com.comarch.szkolenia.abstrakcja.klasy.abstrakcyjne;

public abstract class Algorytm {

    public void oblicz() {
        wczytaj();
        k1();
        k2();
        zapisz();
    }

    public abstract void wczytaj();

    private void k1() {
        System.out.println("przetworzono dane k1");
    }

    private void k2() {
        System.out.println("przetworzono dane k2");
    }

    public abstract void zapisz();
}
