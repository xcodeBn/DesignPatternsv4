package com.designpatterns.behavioral.state;

/**
 * StateDemo - Demonstration of the State design pattern.
 * Shows how the vending machine's behavior changes based on its internal state.
 *
 * The State pattern allows an object to alter its behavior when its internal state changes.
 * The object will appear to change its class.
 *
 * @author Hassan Bazzoun
 */
public class StateDemo {

    public static void main(String[] args) {
        System.out.println("=================================================");
        System.out.println("     STATE DESIGN PATTERN - VENDING MACHINE     ");
        System.out.println("=================================================\n");

        // Scenario 1: Successful purchase
        System.out.println("\n========== SCENARIO 1: Successful Purchase ==========");
        VendingMachine machine = new VendingMachine(5, 10);
        machine.displayCurrentState();

        machine.insertMoney(10);
        machine.selectProduct();
        machine.dispenseProduct();

        // Scenario 2: Insufficient funds
        System.out.println("\n\n========== SCENARIO 2: Insufficient Funds ==========");
        machine.insertMoney(5);
        machine.selectProduct(); // Should ask for more money
        machine.insertMoney(5);  // Add more money
        machine.selectProduct(); // Should work now
        machine.dispenseProduct();

        // Scenario 3: Transaction cancellation
        System.out.println("\n\n========== SCENARIO 3: Transaction Cancellation ==========");
        machine.insertMoney(10);
        machine.cancelRequest(); // Refund the money

        // Scenario 4: Multiple money insertions
        System.out.println("\n\n========== SCENARIO 4: Multiple Money Insertions ==========");
        machine.insertMoney(5);
        machine.insertMoney(3);
        machine.insertMoney(5); // Total: $13, price: $10, change: $3
        machine.selectProduct();
        machine.dispenseProduct();

        // Scenario 5: Invalid operations in idle state
        System.out.println("\n\n========== SCENARIO 5: Invalid Operations in Idle State ==========");
        machine.selectProduct();    // Should ask for money first
        machine.dispenseProduct();  // Should ask for money and selection
        machine.cancelRequest();    // Nothing to cancel

        // Scenario 6: Running out of stock
        System.out.println("\n\n========== SCENARIO 6: Running Out of Stock ==========");
        // Purchase remaining products
        machine.insertMoney(10);
        machine.selectProduct();
        machine.dispenseProduct();

        machine.insertMoney(10);
        machine.selectProduct();
        machine.dispenseProduct();

        // Try to purchase when out of stock
        System.out.println("\nAttempting to use machine when out of stock:");
        machine.insertMoney(10);    // Should be refunded
        machine.selectProduct();    // Should show out of stock

        // Scenario 7: Restocking
        System.out.println("\n\n========== SCENARIO 7: Restocking ==========");
        machine.restock(3);
        machine.insertMoney(10);
        machine.selectProduct();
        machine.dispenseProduct();

        // Scenario 8: Cannot cancel during dispensing
        System.out.println("\n\n========== SCENARIO 8: Cannot Cancel During Dispensing ==========");
        VendingMachine machine2 = new VendingMachine(2, 15);
        machine2.insertMoney(15);
        machine2.selectProduct();
        // In a real scenario, we'd try to cancel during dispensing
        // For demo purposes, we show that cancellation is not allowed in dispensing state
        System.out.println("\nNote: In the dispensing state, cancellation is not allowed.");

        System.out.println("\n\n=================================================");
        System.out.println("  State Pattern Demo Completed Successfully!   ");
        System.out.println("=================================================");

        printPatternSummary();
    }

    /**
     * Print a summary of the State pattern benefits.
     */
    private static void printPatternSummary() {
        System.out.println("\n\n========== STATE PATTERN BENEFITS ==========");
        System.out.println("1. Encapsulates state-specific behavior in separate classes");
        System.out.println("2. Makes state transitions explicit and easy to track");
        System.out.println("3. Eliminates large conditional statements (if-else, switch)");
        System.out.println("4. Makes it easy to add new states without modifying existing code");
        System.out.println("5. Each state class follows Single Responsibility Principle");
        System.out.println("6. Context delegates behavior to the current state object");
        System.out.println("==============================================");
    }
}
