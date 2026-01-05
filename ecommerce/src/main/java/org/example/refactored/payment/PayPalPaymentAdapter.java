package org.example.refactored.payment;

public class PayPalPaymentAdapter implements PaymentProcessor {
    private final PaymentPayPal paymentPayPal;

    public PayPalPaymentAdapter(PaymentPayPal paymentPayPal) {
        this.paymentPayPal = paymentPayPal;
    }

    @Override
    public void makePayment(double amount) {
        paymentPayPal.pay(amount);
    }
}
