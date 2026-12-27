package org.example;

public class Kiosk {
    private int tickets;
    private PricingStrategy pricing;
    private KioskState state;

    public Kiosk() {
        this.tickets = 0;
        this.pricing = new FullPrice();
        this.state = new SelectingState();
    }

    public void addTickets(int count) {
        this.tickets = Math.max(0, this.tickets + count);
    }

    public int getTickets() {
        return tickets;
    }

    public void setPricing(PricingStrategy pricing) {
        this.pricing = pricing;
    }

    void setState(KioskState state) {
        this.state = state;
    }

    public void pay() {
        state.pay(this);
    }

    public void print() {
        state.print(this);
    }

    public String status() {
        return String.format("Durum: %s | Bilet: %d | Tutar: %d TL",
                state.name(), tickets, pricing.price(tickets));
    }
}
