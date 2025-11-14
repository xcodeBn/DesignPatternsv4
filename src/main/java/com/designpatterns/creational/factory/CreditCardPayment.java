package com.designpatterns.creational.factory;

/**
 * Concrete implementation for Credit Card payments.
 * This is a "Concrete Product" in Factory Method pattern.
 *
 * @author Hassan Bazzoun
 */
public class CreditCardPayment implements Payment {

    private String cardNumber;
    private String cardHolderName;
    private String cvv;
    private String expiryDate;

    public CreditCardPayment(String cardNumber, String cardHolderName, String cvv, String expiryDate) {
        this.cardNumber = maskCardNumber(cardNumber);
        this.cardHolderName = cardHolderName;
        this.cvv = "***"; // Never store actual CVV
        this.expiryDate = expiryDate;
    }

    @Override
    public void processPayment(double amount) {
        System.out.println("\n--- Processing Credit Card Payment ---");
        System.out.println("Cardholder: " + cardHolderName);
        System.out.println("Card: " + cardNumber);
        System.out.println("Amount: $" + String.format("%.2f", amount));
        System.out.println("Validating card details...");
        System.out.println("Contacting payment gateway...");
        System.out.println("Payment of $" + String.format("%.2f", amount) + " processed successfully!");
    }

    @Override
    public void refund(String transactionId, double amount) {
        System.out.println("\n--- Processing Credit Card Refund ---");
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Card: " + cardNumber);
        System.out.println("Refund amount: $" + String.format("%.2f", amount));
        System.out.println("Refund processed successfully!");
    }

    @Override
    public String getPaymentMethod() {
        return "Credit Card";
    }

    /**
     * Mask card number for security (show only last 4 digits)
     */
    private String maskCardNumber(String cardNumber) {
        if (cardNumber.length() < 4) {
            return "****";
        }
        return "**** **** **** " + cardNumber.substring(cardNumber.length() - 4);
    }
}
