package com.designpatterns.behavioral.state;

/**
 * OutOfStockState - Concrete state representing when the vending machine is out of stock.
 * In this state, the machine cannot accept money or dispense products until restocked.
 *
 * @author Hassan Bazzoun
 */
public class OutOfStockState implements State {

    private VendingMachine vendingMachine;

    public OutOfStockState(VendingMachine vendingMachine) {
        this.vendingMachine = vendingMachine;
    }

    @Override
    public void insertMoney(int amount) {
        System.out.println("Machine is out of stock! Cannot accept money.");
        System.out.println("Refunding: $" + amount);
    }

    @Override
    public void selectProduct() {
        System.out.println("Machine is out of stock! Please check back later.");
    }

    @Override
    public void dispenseProduct() {
        System.out.println("Machine is out of stock! Cannot dispense product.");
    }

    @Override
    public void cancelRequest() {
        System.out.println("No transaction in progress.");
    }

    @Override
    public String getStateName() {
        return "Out of Stock State";
    }
}
