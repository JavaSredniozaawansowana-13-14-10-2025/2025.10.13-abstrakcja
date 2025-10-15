package com.comarch.szkolenia.abstrakcja.klasy.abstrakcyjne;

public class KlasaDziecko extends KlasaAbstrakcyjna {

    public KlasaDziecko() {
        super(4,6);
    }

    public KlasaDziecko(int x, int y) {
        super(x,y);
    }

    @Override
    void metodaAbstrakcyjna() {
        System.out.println("Metoda abstrakcyjna zaimplementowana w klasie dziecko.");
    }
}
