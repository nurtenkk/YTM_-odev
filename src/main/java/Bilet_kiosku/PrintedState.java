package Bilet_kiosku;

public class PrintedState implements KioskState{
    @Override
    public String name() {
        return "BASILDI";
    }

    @Override
    public void pay(Kiosk kiosk) {
    System.out.println("İslem tamamlandı");
    }

    @Override
    public void print(Kiosk kiosk) {
    System.out.println("bilet zaten basıld");
    }
}
