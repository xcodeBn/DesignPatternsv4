package com.designpatterns.behavioral.strategy;

import java.util.ArrayList;
import java.util.List;

/**
 * Context Class - uses a PaymentStrategy to process payments.
 * The shopping cart can switch between different payment strategies at runtime.
 *
 * @author Hassan Bazzoun
 */
public class ShoppingCart {

    private List<Item> items;
    private PaymentStrategy paymentStrategy;

    /**
     * Constructor to initialize the shopping cart.
     */
    public ShoppingCart() {
        this.items = new ArrayList<>();
    }

    /**
     * Add an item to the shopping cart.
     *
     * @param item the item to add
     */
    public void addItem(Item item) {
        items.add(item);
        System.out.println("Added: " + item.getName() + " - $" + item.getPrice());
    }

    /**
     * Remove an item from the shopping cart.
     *
     * @param item the item to remove
     */
    public void removeItem(Item item) {
        items.remove(item);
        System.out.println("Removed: " + item.getName());
    }

    /**
     * Calculate the total cost of all items in the cart.
     *
     * @return the total cost
     */
    public double calculateTotal() {
        double total = 0;
        for (Item item : items) {
            total += item.getPrice();
        }
        return total;
    }

    /**
     * Set the payment strategy to be used for checkout.
     * This demonstrates runtime strategy switching.
     *
     * @param paymentStrategy the payment strategy to use
     */
    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
        System.out.println("\n--- Payment Method Set: " + paymentStrategy.getStrategyName() + " ---");
    }

    /**
     * Process the checkout using the selected payment strategy.
     */
    public void checkout() {
        if (items.isEmpty()) {
            System.out.println("Shopping cart is empty!");
            return;
        }

        if (paymentStrategy == null) {
            System.out.println("No payment method selected!");
            return;
        }

        double total = calculateTotal();
        System.out.println("\n========== CHECKOUT ==========");
        System.out.println("Items in cart: " + items.size());
        for (Item item : items) {
            System.out.println("  - " + item.getName() + ": $" + item.getPrice());
        }
        System.out.println("------------------------------");
        System.out.println("Total Amount: $" + total);
        System.out.println("Payment Method: " + paymentStrategy.getStrategyName());
        System.out.println("==============================\n");

        paymentStrategy.pay(total);
        System.out.println("\n==============================\n");
    }

    /**
     * Display the current items in the cart.
     */
    public void displayCart() {
        System.out.println("\n--- Shopping Cart ---");
        if (items.isEmpty()) {
            System.out.println("Cart is empty");
        } else {
            for (Item item : items) {
                System.out.println("  - " + item.getName() + ": $" + item.getPrice());
            }
            System.out.println("Total: $" + calculateTotal());
        }
        System.out.println("---------------------\n");
    }

    /**
     * Inner class representing an item in the shopping cart.
     */
    public static class Item {
        private String name;
        private double price;

        /**
         * Constructor to create an item.
         *
         * @param name the name of the item
         * @param price the price of the item
         */
        public Item(String name, double price) {
            this.name = name;
            this.price = price;
        }

        public String getName() {
            return name;
        }

        public double getPrice() {
            return price;
        }
    }
}
