package org.example.refactored.payment;

public class StripePaymentAdapter implements PaymentProcessor {
    private final PaymentStripe paymentStripe;

    public StripePaymentAdapter(PaymentStripe paymentStripe) {
        this.paymentStripe = paymentStripe;
    }

    @Override
    public void makePayment(double amount) {
        paymentStripe.charge(amount);
    }
}
