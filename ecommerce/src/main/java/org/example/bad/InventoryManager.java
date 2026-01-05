package org.example.bad;
import java.util.HashMap;

public class InventoryManager {
    HashMap<Integer, Integer> stock = new HashMap<>();
    HashMap<Integer, Double> prices = new HashMap<>();

    public InventoryManager() {
        stock.put(101, 5);
        prices.put(101, 350.0);
    }

    public boolean isInStock(int productId, int qty) {
        return stock.getOrDefault(productId, 0) >= qty;
    }

    public void reserve(int productId, int qty) {
        int left = stock.get(productId) - qty;
        stock.put(productId, left);
        System.out.println("Reserved " + qty + " of " + productId);
    }

    public double getPrice(int productId) {
        return prices.getOrDefault(productId, 0.0);
    }
}
