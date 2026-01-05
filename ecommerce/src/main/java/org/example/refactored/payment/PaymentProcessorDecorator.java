package org.example.refactored.payment;

public abstract class PaymentProcessorDecorator implements PaymentProcessor {
    protected final PaymentProcessor delegate;

    protected PaymentProcessorDecorator (PaymentProcessor paymentProcessor) {
        this.delegate = paymentProcessor;
    }
}
