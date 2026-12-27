package org.example;

public class PaidState implements KioskState {
    @Override
    public String name() {
        return "ÖDENDİ";
    }

    @Override
    public void print(Kiosk kiosk) {
        kiosk.setState(new PrintedState());
    }
}
