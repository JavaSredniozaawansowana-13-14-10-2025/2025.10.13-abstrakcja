package com.comarch.szkolenia.abstrakcja.klasy.abstrakcyjne;

public abstract class KlasaAbstrakcyjna {
    int x;
    int y;

    public KlasaAbstrakcyjna(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void metodaZwykla() {
        System.out.println("To jest metoda zwykła.");
    }

    abstract void metodaAbstrakcyjna();
}
