package com.comarch.szkolenia.abstrakcja.klasy.abstrakcyjne;

public class MojAlgorytm extends Algorytm {
    @Override
    public void wczytaj() {
        System.out.println("wczytano dane z pliku");
    }

    @Override
    public void zapisz() {
        System.out.println("zapisano dane do bazy");
    }
}
