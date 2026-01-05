package org.example.refactored;
import java.util.HashMap;

public class InventoryManager {
    private final HashMap<Integer, Integer> stock = new HashMap<>();

    public InventoryManager() {
        stock.put(101, 5);
    }

    public boolean isInStock(int productId, int qty) {
        return stock.getOrDefault(productId, 0) >= qty;
    }

    public void reserve(int productId, int qty) {
        int left = stock.get(productId) - qty;
        stock.put(productId, left);
        System.out.println("Reserved " + qty + " of " + productId);
    }
}
