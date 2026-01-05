package org.example.bad;

public class Main {
    public static void main(String[] args) {
        OrderService orderService = new OrderService();
        orderService.placeOrder("user1", 101, 2); // productId 101, qty 2
    }
}