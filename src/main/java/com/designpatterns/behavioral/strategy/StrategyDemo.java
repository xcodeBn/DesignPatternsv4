package com.designpatterns.behavioral.strategy;

/**
 * Demo class demonstrating the Strategy Design Pattern.
 * Shows how payment strategies can be switched at runtime.
 *
 * @author Hassan Bazzoun
 */
public class StrategyDemo {

    public static void main(String[] args) {
        System.out.println("===========================================");
        System.out.println("    STRATEGY PATTERN - PAYMENT DEMO");
        System.out.println("===========================================\n");

        // Create a shopping cart
        ShoppingCart cart = new ShoppingCart();

        // Add items to the cart
        System.out.println("--- Adding Items to Cart ---");
        cart.addItem(new ShoppingCart.Item("Laptop", 999.99));
        cart.addItem(new ShoppingCart.Item("Wireless Mouse", 29.99));
        cart.addItem(new ShoppingCart.Item("USB-C Cable", 15.99));
        cart.addItem(new ShoppingCart.Item("Laptop Bag", 49.99));

        // Display cart
        cart.displayCart();

        // Demonstrate Strategy Pattern - switching payment methods at runtime

        // Scenario 1: Pay with Credit Card
        System.out.println("\n##########################################");
        System.out.println("SCENARIO 1: Paying with Credit Card");
        System.out.println("##########################################");

        PaymentStrategy creditCard = new CreditCardStrategy(
            "1234567890123456",
            "123",
            "12/2025",
            "Hassan Bazzoun"
        );
        cart.setPaymentStrategy(creditCard);
        cart.checkout();

        // Reset cart for next scenario
        cart = new ShoppingCart();
        cart.addItem(new ShoppingCart.Item("Smartphone", 699.99));
        cart.addItem(new ShoppingCart.Item("Phone Case", 19.99));
        cart.addItem(new ShoppingCart.Item("Screen Protector", 9.99));

        // Scenario 2: Pay with PayPal
        System.out.println("\n##########################################");
        System.out.println("SCENARIO 2: Paying with PayPal");
        System.out.println("##########################################");

        PaymentStrategy paypal = new PayPalStrategy(
            "hassan.bazzoun@example.com",
            "securePassword123"
        );
        cart.setPaymentStrategy(paypal);
        cart.checkout();

        // Reset cart for next scenario
        cart = new ShoppingCart();
        cart.addItem(new ShoppingCart.Item("Gaming Console", 499.99));
        cart.addItem(new ShoppingCart.Item("Controller", 59.99));
        cart.addItem(new ShoppingCart.Item("Game Title", 69.99));

        // Scenario 3: Pay with Cryptocurrency
        System.out.println("\n##########################################");
        System.out.println("SCENARIO 3: Paying with Cryptocurrency");
        System.out.println("##########################################");

        PaymentStrategy crypto = new CryptoStrategy(
            "1A1zP1eP5QGefi2DMPTfTL5SLmv7DivfNa",
            "BTC",
            "5Kb8kLf9zgWQnogidDA76MzPL6TsZZY36hWXMssSzNydYXYB9KF1234567890abcdef"
        );
        cart.setPaymentStrategy(crypto);
        cart.checkout();

        // Scenario 4: Switching strategies at runtime
        System.out.println("\n##########################################");
        System.out.println("SCENARIO 4: Switching Payment Method");
        System.out.println("##########################################");

        cart = new ShoppingCart();
        cart.addItem(new ShoppingCart.Item("Headphones", 199.99));
        cart.addItem(new ShoppingCart.Item("Charging Cable", 24.99));

        System.out.println("\n--- First attempt with Credit Card ---");
        cart.setPaymentStrategy(creditCard);
        System.out.println("Customer changes mind...\n");

        System.out.println("--- Switching to PayPal ---");
        cart.setPaymentStrategy(paypal);
        cart.checkout();

        // Scenario 5: Invalid payment strategy
        System.out.println("\n##########################################");
        System.out.println("SCENARIO 5: Invalid Payment Credentials");
        System.out.println("##########################################");

        cart = new ShoppingCart();
        cart.addItem(new ShoppingCart.Item("Tablet", 399.99));

        PaymentStrategy invalidCard = new CreditCardStrategy(
            "123",  // Invalid card number
            "12",   // Invalid CVV
            "",     // Invalid expiry date
            "John Doe"
        );
        cart.setPaymentStrategy(invalidCard);
        cart.checkout();

        System.out.println("\n===========================================");
        System.out.println("    STRATEGY PATTERN DEMO COMPLETE");
        System.out.println("===========================================");
        System.out.println("\nKey Takeaways:");
        System.out.println("1. Payment strategies can be switched at runtime");
        System.out.println("2. New payment methods can be added without modifying existing code");
        System.out.println("3. Each strategy encapsulates its own algorithm");
        System.out.println("4. The context (ShoppingCart) remains independent of concrete strategies");
    }
}
