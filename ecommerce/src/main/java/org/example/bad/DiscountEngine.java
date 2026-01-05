package org.example.bad;

public class DiscountEngine {
    public double calculateDiscount(String userId, double amount) {
        if(userId.equals("vip")) return amount * 0.2;
        if(amount > 1000) return 50;
        return 0;
    }
}
