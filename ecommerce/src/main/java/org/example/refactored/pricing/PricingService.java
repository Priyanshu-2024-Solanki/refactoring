package org.example.refactored.pricing;

import java.util.HashMap;

public class PricingService {
    private final HashMap<Integer, Double> prices = new HashMap<>();

    public PricingService() {
        prices.put(101, 350.0);
    }

    private double getPrice(int productId) {
        return prices.getOrDefault(productId, 0.0);
    }

    private double calculateDiscount(String userId, double amount) {
        if(userId.equals("vip")) return amount * 0.2;
        if(amount > 1000) return 50;
        return 0;
    }

    public double calculateFinalAmount(int productId, int qty, String userId) {
        double price = this.getPrice(productId) * qty;
        double discount = this.calculateDiscount(userId, price);
        return price - discount;
    }
}
