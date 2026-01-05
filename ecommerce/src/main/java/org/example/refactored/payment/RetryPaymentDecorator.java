package org.example.refactored.payment;

public class RetryPaymentDecorator extends PaymentProcessorDecorator {

    private final int maxTries;

    public RetryPaymentDecorator(PaymentProcessor delegate, int maxTries) {
        super(delegate);
        this.maxTries = maxTries;
    }

    @Override
    public void makePayment(double amount) {
        int attempts = 0;
        while (true) {
            try {
                delegate.makePayment(amount);
                return;
            } catch (RuntimeException ex) {
                attempts++;
                if (attempts >= maxTries) {
                    throw ex;
                }
            }
        }
    }
}
