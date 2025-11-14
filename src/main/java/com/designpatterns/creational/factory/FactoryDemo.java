package com.designpatterns.creational.factory;

import com.designpatterns.creational.factory.PaymentFactory.PaymentType;

/**
 * Demo class to demonstrate the Factory Method pattern.
 * Shows how factory pattern simplifies object creation and makes code more maintainable.
 *
 * @author Hassan Bazzoun
 */
public class FactoryDemo {

    public static void main(String[] args) {
        System.out.println("=== Factory Method Pattern Demo ===\n");
        System.out.println("Scenario: E-commerce checkout with multiple payment options\n");

        // Demo 1: Using factory to create different payment types
        demonstratePaymentFactory();

        System.out.println("\n" + "=".repeat(60) + "\n");

        // Demo 2: Real-world checkout scenario
        demonstrateCheckoutProcess();

        System.out.println("\n" + "=".repeat(60) + "\n");

        // Demo 3: Adding new payment method (showing extensibility)
        demonstrateExtensibility();
    }

    /**
     * Demo 1: Show how factory creates different payment objects
     */
    private static void demonstratePaymentFactory() {
        System.out.println("Demo 1: Creating Different Payment Methods");
        System.out.println("-".repeat(50));

        // Create Credit Card payment
        System.out.println("\n1. Creating Credit Card payment:");
        Payment creditCard = PaymentFactory.createPayment(
            PaymentType.CREDIT_CARD,
            "1234567890123456",
            "John Doe",
            "123",
            "12/25"
        );
        System.out.println("Created payment method: " + creditCard.getPaymentMethod());

        // Create PayPal payment
        System.out.println("\n2. Creating PayPal payment:");
        Payment paypal = PaymentFactory.createPayment(
            PaymentType.PAYPAL,
            "john.doe@example.com",
            "securePassword123"
        );
        System.out.println("Created payment method: " + paypal.getPaymentMethod());

        // Create Cryptocurrency payment
        System.out.println("\n3. Creating Cryptocurrency payment:");
        Payment crypto = PaymentFactory.createPayment(
            PaymentType.CRYPTOCURRENCY,
            "1A1zP1eP5QGefi2DMPTfTL5SLmv7DivfNa",
            "BTC"
        );
        System.out.println("Created payment method: " + crypto.getPaymentMethod());

        System.out.println("\nNotice: Client code doesn't need to use 'new' keyword!");
        System.out.println("Factory handles object creation complexity.");
    }

    /**
     * Demo 2: Simulate realistic checkout process
     */
    private static void demonstrateCheckoutProcess() {
        System.out.println("Demo 2: E-commerce Checkout Process");
        System.out.println("-".repeat(50));

        double cartTotal = 299.99;
        System.out.println("Shopping cart total: $" + String.format("%.2f", cartTotal));

        // Customer chooses payment method at checkout
        System.out.println("\nCustomer selects: Credit Card");

        // Factory creates appropriate payment object
        Payment payment = PaymentFactory.createCreditCardPayment(
            "4532123456789012",
            "Jane Smith",
            "456",
            "08/26"
        );

        // Process payment - client code works with Payment interface
        payment.processPayment(cartTotal);

        // Simulate a partial refund
        System.out.println("\n--- Customer returns one item ---");
        payment.refund("TXN-2024-001", 49.99);
    }

    /**
     * Demo 3: Show how easy it is to extend with new payment methods
     */
    private static void demonstrateExtensibility() {
        System.out.println("Demo 3: Extensibility - Supporting Multiple Cryptocurrencies");
        System.out.println("-".repeat(50));

        System.out.println("\nWithout changing existing code, we can support new payment types:");

        // Bitcoin payment
        Payment btcPayment = PaymentFactory.createCryptoPayment(
            "bc1qxy2kgdygjrsqtzq2n0yrf2493p83kkfjhx0wlh",
            "BTC"
        );
        btcPayment.processPayment(150.00);

        // Ethereum payment
        Payment ethPayment = PaymentFactory.createCryptoPayment(
            "0x742d35Cc6634C0532925a3b844Bc9e7595f0bEb",
            "ETH"
        );
        ethPayment.processPayment(89.50);

        System.out.println("\n--- Benefits of Factory Pattern ---");
        System.out.println("✓ Easy to add new payment methods");
        System.out.println("✓ Client code doesn't change when adding new types");
        System.out.println("✓ Centralized object creation logic");
        System.out.println("✓ Loose coupling between client and concrete classes");
    }

    /**
     * Example of how you might use this in a real application
     */
    @SuppressWarnings("unused")
    private static void realWorldUsageExample() {
        // In a real web application, you might get payment type from user input
        String userSelectedMethod = "PAYPAL"; // From UI dropdown/form

        // Convert string to enum
        PaymentType paymentType = PaymentType.valueOf(userSelectedMethod);

        // Factory creates the right payment object
        Payment payment = PaymentFactory.createPayment(
            paymentType,
            "user@example.com",
            "password"
        );

        // Process payment
        payment.processPayment(99.99);

        // The beauty: This code works regardless of payment type!
        // To add a new payment method, you just:
        // 1. Create new class implementing Payment
        // 2. Add enum value
        // 3. Add case in factory method
        // Client code doesn't change!
    }
}
