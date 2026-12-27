package Bilet_kiosku;

public class FullPrice implements PricingStrategy{
    @Override
    public int price(int ticket) {
        return ticket*100;
    }
}
