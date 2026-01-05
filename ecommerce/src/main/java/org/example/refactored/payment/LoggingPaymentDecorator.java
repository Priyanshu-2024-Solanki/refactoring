package org.example.refactored.payment;

import org.example.refactored.Logger;

public class LoggingPaymentDecorator extends PaymentProcessorDecorator {

    private final Logger logger;

    public LoggingPaymentDecorator(PaymentProcessor delegate, Logger logger) {
        super(delegate);
        this.logger = logger;
    }

    @Override
    public void makePayment(double amount) {
        logger.log("Starting payment of amount: " + amount);
        delegate.makePayment(amount);
        logger.log("Payment completed successfully");
    }
}
