package org.example.refactored.order;


public class OrderNotificationContext {
    private final String userId;
    private final int productId;
    private final int qty;
    private final double amount;

    public OrderNotificationContext(String userId,
                                    int productId,
                                    int qty,
                                    double amount) {
        this.userId = userId;
        this.productId = productId;
        this.qty = qty;
        this.amount = amount;
    }

    public String getUserId() {
        return userId;
    }

    public int getProductId() {
        return productId;
    }

    public int getQty() {
        return qty;
    }

    public double getAmount() {
        return amount;
    }
}
