package com.designpatterns.creational.factory;

/**
 * Concrete implementation for PayPal payments.
 * This is a "Concrete Product" in Factory Method pattern.
 *
 * @author Hassan Bazzoun
 */
public class PayPalPayment implements Payment {

    private String email;
    private String password; // In real app, this would be token-based auth

    public PayPalPayment(String email, String password) {
        this.email = email;
        this.password = "********"; // Never store actual password
    }

    @Override
    public void processPayment(double amount) {
        System.out.println("\n--- Processing PayPal Payment ---");
        System.out.println("PayPal Account: " + email);
        System.out.println("Amount: $" + String.format("%.2f", amount));
        System.out.println("Redirecting to PayPal...");
        System.out.println("Authenticating user...");
        System.out.println("Payment of $" + String.format("%.2f", amount) + " processed via PayPal!");
    }

    @Override
    public void refund(String transactionId, double amount) {
        System.out.println("\n--- Processing PayPal Refund ---");
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("PayPal Account: " + email);
        System.out.println("Refund amount: $" + String.format("%.2f", amount));
        System.out.println("Refund will appear in PayPal balance within 24 hours!");
    }

    @Override
    public String getPaymentMethod() {
        return "PayPal";
    }
}
