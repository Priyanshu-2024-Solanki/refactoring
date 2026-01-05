package org.example.bad;

public class OrderService {
    PaymentPayPal paypal = new PaymentPayPal();
    PaymentStripe stripe = new PaymentStripe();
    NotificationEmail email = new NotificationEmail();
    NotificationSms sms = new NotificationSms();
    InventoryManager inventory = new InventoryManager();
    DiscountEngine discountEngine = new DiscountEngine();
    ReportGenerator report = new ReportGenerator();
    Logger logger = new Logger();

    public void placeOrder(String userId, int productId, int qty) {
        logger.log("Start order for user " + userId);

        if(!inventory.isInStock(productId, qty)) {
            System.out.println("Out of stock");
            logger.log("Out of stock for product " + productId);
            return;
        }

        double price = inventory.getPrice(productId) * qty;
        double discount = discountEngine.calculateDiscount(userId, price);
        double finalAmount = price - discount;

        // Randomly pick payment provider
        if(finalAmount % 2 == 0) {
            paypal.pay(finalAmount);
        } else {
            stripe.charge(finalAmount);
        }

        inventory.reserve(productId, qty);
        email.sendEmail(userId, "Your order is placed. Amount: " + finalAmount);
        sms.sendSms(userId, "Order placed: " + productId);
        report.generateReport(userId, productId, qty, finalAmount);

        logger.log("Order completed for " + userId);
    }
}
