package com.designpatterns.behavioral.strategy;

/**
 * Concrete Strategy - implements credit card payment processing.
 *
 * @author Hassan Bazzoun
 */
public class CreditCardStrategy implements PaymentStrategy {

    private String cardNumber;
    private String cvv;
    private String expiryDate;
    private String cardHolderName;

    /**
     * Constructor to initialize credit card payment details.
     *
     * @param cardNumber the credit card number
     * @param cvv the card verification value
     * @param expiryDate the expiry date of the card
     * @param cardHolderName the name on the card
     */
    public CreditCardStrategy(String cardNumber, String cvv, String expiryDate, String cardHolderName) {
        this.cardNumber = cardNumber;
        this.cvv = cvv;
        this.expiryDate = expiryDate;
        this.cardHolderName = cardHolderName;
    }

    @Override
    public void pay(double amount) {
        if (validate()) {
            System.out.println("Processing Credit Card Payment...");
            System.out.println("Amount: $" + amount);
            System.out.println("Card Holder: " + cardHolderName);
            System.out.println("Card Number: **** **** **** " + cardNumber.substring(cardNumber.length() - 4));
            System.out.println("Payment successful via Credit Card!");
        } else {
            System.out.println("Credit Card payment validation failed!");
        }
    }

    @Override
    public boolean validate() {
        // Simple validation logic
        if (cardNumber == null || cardNumber.length() != 16) {
            System.out.println("Invalid card number!");
            return false;
        }
        if (cvv == null || cvv.length() != 3) {
            System.out.println("Invalid CVV!");
            return false;
        }
        if (expiryDate == null || expiryDate.isEmpty()) {
            System.out.println("Invalid expiry date!");
            return false;
        }
        return true;
    }

    @Override
    public String getStrategyName() {
        return "Credit Card";
    }
}
