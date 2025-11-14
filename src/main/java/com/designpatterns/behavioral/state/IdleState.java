package com.designpatterns.behavioral.state;

/**
 * IdleState - Concrete state representing the idle/ready state of the vending machine.
 * In this state, the machine is waiting for customer interaction.
 *
 * @author Hassan Bazzoun
 */
public class IdleState implements State {

    private VendingMachine vendingMachine;

    public IdleState(VendingMachine vendingMachine) {
        this.vendingMachine = vendingMachine;
    }

    @Override
    public void insertMoney(int amount) {
        System.out.println("Money inserted: $" + amount);
        vendingMachine.setCurrentBalance(amount);
        System.out.println("Current balance: $" + vendingMachine.getCurrentBalance());
        vendingMachine.setState(vendingMachine.getHasMoneyState());
    }

    @Override
    public void selectProduct() {
        System.out.println("Please insert money first!");
    }

    @Override
    public void dispenseProduct() {
        System.out.println("Please insert money and select a product first!");
    }

    @Override
    public void cancelRequest() {
        System.out.println("No transaction in progress. Nothing to cancel.");
    }

    @Override
    public String getStateName() {
        return "Idle State";
    }
}
