package org.example.refactored.payment;

public class PaymentPayPal {
    public void pay(double amount) {
        System.out.println("Connecting to PayPal...");
        System.out.println("Paying " + amount + " via PayPal");
    }
}
