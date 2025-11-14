package com.designpatterns.behavioral.state;

/**
 * HasMoneyState - Concrete state representing when the vending machine has received money.
 * In this state, the customer can select a product or request a refund.
 *
 * @author Hassan Bazzoun
 */
public class HasMoneyState implements State {

    private VendingMachine vendingMachine;

    public HasMoneyState(VendingMachine vendingMachine) {
        this.vendingMachine = vendingMachine;
    }

    @Override
    public void insertMoney(int amount) {
        System.out.println("Additional money inserted: $" + amount);
        vendingMachine.setCurrentBalance(vendingMachine.getCurrentBalance() + amount);
        System.out.println("Current balance: $" + vendingMachine.getCurrentBalance());
    }

    @Override
    public void selectProduct() {
        int productPrice = vendingMachine.getProductPrice();
        int currentBalance = vendingMachine.getCurrentBalance();

        if (vendingMachine.getProductCount() <= 0) {
            System.out.println("Product is out of stock! Refunding money...");
            System.out.println("Refunded: $" + currentBalance);
            vendingMachine.setCurrentBalance(0);
            vendingMachine.setState(vendingMachine.getOutOfStockState());
            return;
        }

        if (currentBalance >= productPrice) {
            System.out.println("Product selected. Price: $" + productPrice);
            int change = currentBalance - productPrice;
            if (change > 0) {
                System.out.println("Returning change: $" + change);
            }
            vendingMachine.setCurrentBalance(0);
            vendingMachine.setState(vendingMachine.getDispensingState());
        } else {
            System.out.println("Insufficient balance! Product price: $" + productPrice +
                             ", Your balance: $" + currentBalance);
            System.out.println("Please insert $" + (productPrice - currentBalance) + " more.");
        }
    }

    @Override
    public void dispenseProduct() {
        System.out.println("Please select a product first!");
    }

    @Override
    public void cancelRequest() {
        int currentBalance = vendingMachine.getCurrentBalance();
        System.out.println("Transaction cancelled. Refunding: $" + currentBalance);
        vendingMachine.setCurrentBalance(0);
        vendingMachine.setState(vendingMachine.getIdleState());
    }

    @Override
    public String getStateName() {
        return "Has Money State";
    }
}
