package com.comarch.szkolenia.abstrakcja.klasy.abstrakcyjne;

public class AlgorytmInternetowy extends Algorytm {
    @Override
    public void wczytaj() {
        System.out.println("wczytano dane z internetu");
    }

    @Override
    public void zapisz() {
        System.out.println("zapisano dane do internetu");
    }
}
