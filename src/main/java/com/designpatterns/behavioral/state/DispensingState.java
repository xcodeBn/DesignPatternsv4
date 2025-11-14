package com.designpatterns.behavioral.state;

/**
 * DispensingState - Concrete state representing the dispensing state of the vending machine.
 * In this state, the machine is dispensing the product to the customer.
 *
 * @author Hassan Bazzoun
 */
public class DispensingState implements State {

    private VendingMachine vendingMachine;

    public DispensingState(VendingMachine vendingMachine) {
        this.vendingMachine = vendingMachine;
    }

    @Override
    public void insertMoney(int amount) {
        System.out.println("Please wait, currently dispensing product. Cannot accept money now.");
    }

    @Override
    public void selectProduct() {
        System.out.println("Please wait, currently dispensing product.");
    }

    @Override
    public void dispenseProduct() {
        System.out.println("Dispensing product...");

        // Simulate dispensing delay
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        vendingMachine.decrementProductCount();
        System.out.println("Product dispensed! Enjoy your purchase.");
        System.out.println("Remaining products in stock: " + vendingMachine.getProductCount());

        // Check if out of stock
        if (vendingMachine.getProductCount() <= 0) {
            System.out.println("Machine is now out of stock!");
            vendingMachine.setState(vendingMachine.getOutOfStockState());
        } else {
            vendingMachine.setState(vendingMachine.getIdleState());
        }
    }

    @Override
    public void cancelRequest() {
        System.out.println("Too late! Product is being dispensed. Cannot cancel now.");
    }

    @Override
    public String getStateName() {
        return "Dispensing State";
    }
}
