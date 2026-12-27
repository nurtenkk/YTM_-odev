package Bilet_kiosku;

public class Kiosk {
    private int ticketCount;
    private KioskState kioskState;
    private PricingStrategy pricingStrategy;

    public Kiosk() {
        ticketCount=0;
         kioskState=new SelectingState();
         pricingStrategy=new FullPrice();
    }
    public void addTicket(int count){
        if(kioskState instanceof SelectingState && count>0){
            ticketCount+=count;
            System.out.println(count+"bilet eklendi");

        }
    }
    public void removeTicket(int count){
        if(kioskState instanceof SelectingState && count>0){
            ticketCount=Math.max(0, ticketCount-count);
            System.out.println(count+" bilet geri alindi");
        }
    }
    public void setKioskState(KioskState kioskState) {
        this.kioskState = kioskState;
    }
    public void setPricingStrategy(PricingStrategy pricingStrategy) {
        this.pricingStrategy = pricingStrategy;
    }
    public void pay(){
        int total= pricingStrategy.price(ticketCount);
        System.out.println("toplam tutar"+total+"TL");
        kioskState.pay(this);
    }
    public void print(){
        kioskState.print(this);
    }
    public String status(){
        return kioskState.name();

    }
    public int getTicketCount(){
        return ticketCount;
    }

}
