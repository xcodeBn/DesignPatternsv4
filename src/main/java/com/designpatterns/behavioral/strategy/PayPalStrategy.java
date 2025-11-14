package com.designpatterns.behavioral.strategy;

/**
 * Concrete Strategy - implements PayPal payment processing.
 *
 * @author Hassan Bazzoun
 */
public class PayPalStrategy implements PaymentStrategy {

    private String email;
    private String password;

    /**
     * Constructor to initialize PayPal payment details.
     *
     * @param email the PayPal account email
     * @param password the PayPal account password
     */
    public PayPalStrategy(String email, String password) {
        this.email = email;
        this.password = password;
    }

    @Override
    public void pay(double amount) {
        if (validate()) {
            System.out.println("Processing PayPal Payment...");
            System.out.println("Amount: $" + amount);
            System.out.println("Email: " + email);
            System.out.println("Connecting to PayPal API...");
            System.out.println("Authentication successful!");
            System.out.println("Payment successful via PayPal!");
        } else {
            System.out.println("PayPal payment validation failed!");
        }
    }

    @Override
    public boolean validate() {
        // Simple validation logic
        if (email == null || !email.contains("@")) {
            System.out.println("Invalid email address!");
            return false;
        }
        if (password == null || password.length() < 6) {
            System.out.println("Invalid password!");
            return false;
        }
        return true;
    }

    @Override
    public String getStrategyName() {
        return "PayPal";
    }
}
