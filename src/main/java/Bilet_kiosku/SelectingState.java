package Bilet_kiosku;

public class SelectingState implements KioskState{
    @Override
    public String name() {
        return "SECİM";
    }

    @Override
    public void pay(Kiosk kiosk) {
    if(kiosk.getTicketCount()<=0){
        System.out.println("önce bilet alın");
        return;
    }System.out.println("ödeme yapıldı");
    kiosk.setKioskState(new PaidState());
    }

    @Override
    public void print(Kiosk kiosk) {
    System.out.println("odeme yapılmadan bilet basılmaz");
    }
}
