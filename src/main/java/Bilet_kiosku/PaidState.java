package Bilet_kiosku;

public class PaidState implements KioskState{
    @Override
    public String name() {
        return "ODENDİ";
    }

    @Override
    public void pay(Kiosk kiosk) {
        System.out.println("Odeme zaten yapıldı");
    }

    @Override
    public void print(Kiosk kiosk) {
        System.out.println("Bilet basılıyor..");
        kiosk.setKioskState(new PrintedState());
    }
}
