package org.example;

@FunctionalInterface
public interface PricingStrategy {
    int price(int tickets);
}
