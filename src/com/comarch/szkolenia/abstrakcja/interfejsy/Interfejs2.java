package com.comarch.szkolenia.abstrakcja.interfejsy;

public interface Interfejs2 {
    void method2();
    int x();

    default void y() {
        System.out.println("y z interfejsu2");
    }
}
