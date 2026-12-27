package org.example;

public class FullPrice implements PricingStrategy {
    @Override
    public int price(int tickets) {
        return tickets * 100;
    }
}
