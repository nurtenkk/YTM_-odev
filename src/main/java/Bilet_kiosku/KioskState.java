package Bilet_kiosku;

public interface KioskState {
    String name();
    void pay(Kiosk kiosk);
    void print(Kiosk kiosk);
}
