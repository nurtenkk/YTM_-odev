package org.example;

public class SelectingState implements KioskState {
    @Override
    public String name() {
        return "SEÇİM";
    }

    @Override
    public void pay(Kiosk kiosk) {
        if (kiosk.getTickets() <= 0) {
            throw new IllegalStateException("Ödeme için en az 1 bilet seçilmelidir.");
        }
        kiosk.setState(new PaidState());
    }
}
