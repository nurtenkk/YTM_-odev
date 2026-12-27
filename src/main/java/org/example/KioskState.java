package org.example;

public interface KioskState {
    String name();

    default void pay(Kiosk kiosk) {
        throw new IllegalStateException("Bu durumda ödeme yapılamaz: " + name());
    }

    default void print(Kiosk kiosk) {
        throw new IllegalStateException("Bu durumda bilet basılamaz: " + name());
    }
}
