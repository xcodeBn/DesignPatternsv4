package com.designpatterns.behavioral.state;

/**
 * VendingMachine - Context class for the State design pattern.
 * Maintains a reference to the current state and delegates behavior to it.
 * The vending machine's behavior changes based on its internal state.
 *
 * @author Hassan Bazzoun
 */
public class VendingMachine {

    // All possible states
    private State idleState;
    private State hasMoneyState;
    private State dispensingState;
    private State outOfStockState;

    // Current state
    private State currentState;

    // Vending machine properties
    private int productCount;
    private int productPrice;
    private int currentBalance;

    /**
     * Constructor initializes the vending machine with products.
     *
     * @param productCount initial number of products
     * @param productPrice price of each product
     */
    public VendingMachine(int productCount, int productPrice) {
        // Initialize all states
        this.idleState = new IdleState(this);
        this.hasMoneyState = new HasMoneyState(this);
        this.dispensingState = new DispensingState(this);
        this.outOfStockState = new OutOfStockState(this);

        // Set initial properties
        this.productCount = productCount;
        this.productPrice = productPrice;
        this.currentBalance = 0;

        // Set initial state based on stock
        if (productCount > 0) {
            this.currentState = idleState;
            System.out.println("Vending Machine initialized with " + productCount +
                             " products at $" + productPrice + " each.");
        } else {
            this.currentState = outOfStockState;
            System.out.println("Vending Machine initialized but is out of stock!");
        }
    }

    // State transition methods

    /**
     * Insert money into the vending machine.
     *
     * @param amount amount of money to insert
     */
    public void insertMoney(int amount) {
        System.out.println("\n>>> Inserting money...");
        currentState.insertMoney(amount);
        displayCurrentState();
    }

    /**
     * Select a product from the vending machine.
     */
    public void selectProduct() {
        System.out.println("\n>>> Selecting product...");
        currentState.selectProduct();
        displayCurrentState();
    }

    /**
     * Dispense the product.
     */
    public void dispenseProduct() {
        System.out.println("\n>>> Dispensing...");
        currentState.dispenseProduct();
        displayCurrentState();
    }

    /**
     * Cancel the current transaction.
     */
    public void cancelRequest() {
        System.out.println("\n>>> Cancelling request...");
        currentState.cancelRequest();
        displayCurrentState();
    }

    /**
     * Restock the vending machine.
     *
     * @param count number of products to add
     */
    public void restock(int count) {
        System.out.println("\n>>> Restocking machine with " + count + " products...");
        this.productCount += count;
        System.out.println("Machine restocked! Total products: " + this.productCount);

        // If machine was out of stock, transition to idle state
        if (currentState == outOfStockState) {
            setState(idleState);
            System.out.println("Machine is now available for use.");
        }
        displayCurrentState();
    }

    /**
     * Display the current state of the vending machine.
     */
    public void displayCurrentState() {
        System.out.println("--------------------------------------------------");
        System.out.println("Current State: " + currentState.getStateName());
        System.out.println("Products in stock: " + productCount);
        System.out.println("Current balance: $" + currentBalance);
        System.out.println("--------------------------------------------------");
    }

    // Getters and setters

    public void setState(State state) {
        this.currentState = state;
    }

    public State getIdleState() {
        return idleState;
    }

    public State getHasMoneyState() {
        return hasMoneyState;
    }

    public State getDispensingState() {
        return dispensingState;
    }

    public State getOutOfStockState() {
        return outOfStockState;
    }

    public int getProductCount() {
        return productCount;
    }

    public void decrementProductCount() {
        if (productCount > 0) {
            productCount--;
        }
    }

    public int getProductPrice() {
        return productPrice;
    }

    public int getCurrentBalance() {
        return currentBalance;
    }

    public void setCurrentBalance(int currentBalance) {
        this.currentBalance = currentBalance;
    }
}
