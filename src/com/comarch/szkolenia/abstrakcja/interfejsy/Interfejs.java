package com.comarch.szkolenia.abstrakcja.interfejsy;

public interface Interfejs {
    int pole = 10;

    int x(int a, int b);
    void y(String s);
    String z();

    default void metodaDomyslna() {
        k1();
        k2();
        k3();
        k4();
    }

    private void k1() {
        System.out.println("K1");
    }

    private void k2() {
        System.out.println("K2");
    }

    private void k3() {
        System.out.println("K3");
    }

    private void k4() {
        System.out.println("K4");
    }
}
