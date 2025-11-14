package com.designpatterns.behavioral.strategy;

/**
 * Strategy Interface - defines the common interface for all payment strategies.
 * This allows different payment algorithms to be used interchangeably.
 *
 * @author Hassan Bazzoun
 */
public interface PaymentStrategy {

    /**
     * Process a payment of the specified amount.
     *
     * @param amount the amount to be paid
     */
    void pay(double amount);

    /**
     * Validate payment credentials before processing.
     *
     * @return true if the payment method is valid, false otherwise
     */
    boolean validate();

    /**
     * Get the name of this payment strategy.
     *
     * @return the name of the payment strategy
     */
    String getStrategyName();
}
