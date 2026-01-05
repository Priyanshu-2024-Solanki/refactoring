package org.example.bad;

public class ReportGenerator {
    public void generateReport(String userId, int productId, int qty, double amount) {
        System.out.println("Generating report: user=" + userId + ", product=" + productId + ", qty=" + qty + ", amount=" + amount);
    }
}
