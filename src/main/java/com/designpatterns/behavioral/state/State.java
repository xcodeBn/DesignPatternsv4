package com.designpatterns.behavioral.state;

/**
 * State interface for the State design pattern.
 * Defines the common interface for all concrete states.
 * Each state will handle specific actions differently based on the vending machine's current state.
 *
 * @author Hassan Bazzoun
 */
public interface State {

    /**
     * Handle the insertion of money into the vending machine.
     *
     * @param amount the amount of money inserted
     */
    void insertMoney(int amount);

    /**
     * Handle the selection of a product.
     */
    void selectProduct();

    /**
     * Handle the dispensing of the product.
     */
    void dispenseProduct();

    /**
     * Handle the cancellation/refund request.
     */
    void cancelRequest();

    /**
     * Get a description of the current state.
     *
     * @return the state description
     */
    String getStateName();
}
