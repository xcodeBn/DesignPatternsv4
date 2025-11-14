package com.designpatterns.creational.factory;

/**
 * Payment interface - defines the contract for all payment methods.
 * This is the "Product" in Factory Method pattern terminology.
 *
 * @author Hassan Bazzoun
 */
public interface Payment {

    /**
     * Process a payment of given amount
     * @param amount the amount to process
     */
    void processPayment(double amount);

    /**
     * Refund a payment
     * @param transactionId the transaction to refund
     * @param amount the amount to refund
     */
    void refund(String transactionId, double amount);

    /**
     * Get payment method name
     * @return the name of the payment method
     */
    String getPaymentMethod();
}
