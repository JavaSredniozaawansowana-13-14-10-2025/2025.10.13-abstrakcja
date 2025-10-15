package com.comarch.szkolenia.abstrakcja.interfejsy;

public interface Interfejs1 {
    void method1();
    int x();

    default void y() {
        System.out.println("y z interfejsu1");
    }
}
