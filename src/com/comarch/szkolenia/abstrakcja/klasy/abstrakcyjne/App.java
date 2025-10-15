package com.comarch.szkolenia.abstrakcja.klasy.abstrakcyjne;

public class App {
    public static void main(String[] args) {
        KlasaAbstrakcyjna klasaAbstrakcyjna = new KlasaDziecko(3, 7);

        klasaAbstrakcyjna.metodaAbstrakcyjna();

        Algorytm algorytm = new MojAlgorytm();
        algorytm.oblicz();

        Algorytm algorytm2 = new AlgorytmInternetowy();
        algorytm2.oblicz();
    }
}
