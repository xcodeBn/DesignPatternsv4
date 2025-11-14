package com.designpatterns.structural.decorator;

/**
 * Demonstration class for the Decorator Design Pattern using a Coffee Shop example.
 *
 * This demo shows how the Decorator pattern allows you to:
 * 1. Add responsibilities to objects dynamically
 * 2. Provide a flexible alternative to subclassing for extending functionality
 * 3. Compose behaviors by wrapping objects in decorators
 * 4. Follow the Open/Closed Principle (open for extension, closed for modification)
 *
 * In this coffee shop scenario, customers can start with a simple coffee and
 * add any combination of milk, sugar, and whipped cream. Each addition is a
 * decorator that wraps the previous coffee object, adding its own cost and
 * description.
 *
 * Key Benefits Demonstrated:
 * - New decorators can be added without modifying existing code
 * - Decorators can be combined in any order and any number of times
 * - The core Coffee interface remains simple and unchanged
 * - Each decorator has a single, well-defined responsibility
 *
 * @author Hassan Bazzoun
 */
public class DecoratorDemo {

    /**
     * Main method to demonstrate various coffee customizations using decorators.
     *
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        System.out.println("=== Welcome to the Coffee Shop ===\n");
        System.out.println("Demonstrating the Decorator Design Pattern\n");

        // Example 1: Simple coffee with no additions
        System.out.println("--- Order 1: Basic Coffee ---");
        Coffee coffee1 = new SimpleCoffee();
        printOrder(coffee1);

        // Example 2: Coffee with milk
        System.out.println("\n--- Order 2: Coffee with Milk ---");
        Coffee coffee2 = new SimpleCoffee();
        coffee2 = new MilkDecorator(coffee2);
        printOrder(coffee2);

        // Example 3: Coffee with milk and sugar
        System.out.println("\n--- Order 3: Coffee with Milk and Sugar ---");
        Coffee coffee3 = new SimpleCoffee();
        coffee3 = new MilkDecorator(coffee3);
        coffee3 = new SugarDecorator(coffee3);
        printOrder(coffee3);

        // Example 4: Fancy coffee with all additions
        System.out.println("\n--- Order 4: Deluxe Coffee (Milk, Sugar, Whipped Cream) ---");
        Coffee coffee4 = new SimpleCoffee();
        coffee4 = new MilkDecorator(coffee4);
        coffee4 = new SugarDecorator(coffee4);
        coffee4 = new WhipDecorator(coffee4);
        printOrder(coffee4);

        // Example 5: Extra sweet coffee (double sugar)
        System.out.println("\n--- Order 5: Extra Sweet Coffee (Milk, Double Sugar) ---");
        Coffee coffee5 = new SimpleCoffee();
        coffee5 = new MilkDecorator(coffee5);
        coffee5 = new SugarDecorator(coffee5);
        coffee5 = new SugarDecorator(coffee5); // Adding sugar twice
        printOrder(coffee5);

        // Example 6: Dessert coffee (whipped cream only)
        System.out.println("\n--- Order 6: Dessert Coffee (Whipped Cream only) ---");
        Coffee coffee6 = new SimpleCoffee();
        coffee6 = new WhipDecorator(coffee6);
        printOrder(coffee6);

        // Example 7: Complex order - showing decorator composition flexibility
        System.out.println("\n--- Order 7: Custom Order (Sugar, Milk, Whipped Cream, Sugar) ---");
        Coffee coffee7 = new SimpleCoffee();
        coffee7 = new SugarDecorator(coffee7);
        coffee7 = new MilkDecorator(coffee7);
        coffee7 = new WhipDecorator(coffee7);
        coffee7 = new SugarDecorator(coffee7); // Extra sugar at the end
        printOrder(coffee7);

        System.out.println("\n=== Thank you for visiting! ===");

        // Print pattern explanation
        printPatternExplanation();
    }

    /**
     * Helper method to print order details in a formatted way.
     *
     * @param coffee The coffee order to print
     */
    private static void printOrder(Coffee coffee) {
        System.out.println("Description: " + coffee.getDescription());
        System.out.printf("Total Cost: $%.2f%n", coffee.getCost());
    }

    /**
     * Prints an explanation of how the Decorator pattern works in this example.
     */
    private static void printPatternExplanation() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("DECORATOR PATTERN EXPLANATION");
        System.out.println("=".repeat(60));
        System.out.println();
        System.out.println("How it works:");
        System.out.println("1. Start with a base component (SimpleCoffee)");
        System.out.println("2. Wrap it with decorators (MilkDecorator, SugarDecorator, etc.)");
        System.out.println("3. Each decorator adds its functionality to the wrapped object");
        System.out.println("4. Decorators can be stacked in any order and combination");
        System.out.println();
        System.out.println("Structure:");
        System.out.println("  Coffee (interface)");
        System.out.println("    ├── SimpleCoffee (concrete component)");
        System.out.println("    └── CoffeeDecorator (base decorator)");
        System.out.println("          ├── MilkDecorator (+$0.50)");
        System.out.println("          ├── SugarDecorator (+$0.20)");
        System.out.println("          └── WhipDecorator (+$0.70)");
        System.out.println();
        System.out.println("Benefits:");
        System.out.println("  ✓ Add functionality dynamically at runtime");
        System.out.println("  ✓ More flexible than static inheritance");
        System.out.println("  ✓ Single Responsibility - each decorator has one job");
        System.out.println("  ✓ Open/Closed Principle - extend without modifying");
        System.out.println("  ✓ Compose behaviors freely");
        System.out.println();
        System.out.println("Real-world uses:");
        System.out.println("  • Java I/O streams (BufferedReader, InputStreamReader)");
        System.out.println("  • GUI component enhancement (borders, scrollbars)");
        System.out.println("  • Middleware in web frameworks");
        System.out.println("  • Compression and encryption wrappers");
        System.out.println("=".repeat(60));
    }
}
