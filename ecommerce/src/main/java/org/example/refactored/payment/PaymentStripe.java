package org.example.refactored.payment;

public class PaymentStripe {
    public void charge(double amount) {
        System.out.println("Connecting to Stripe...");
        System.out.println("Charging " + amount + " via Stripe");
    }
}
