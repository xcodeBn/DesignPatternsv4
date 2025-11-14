# Strategy Design Pattern

## Author
Hassan Bazzoun

## Overview
The Strategy pattern is a behavioral design pattern that defines a family of algorithms, encapsulates each one, and makes them interchangeable. Strategy lets the algorithm vary independently from clients that use it.

## Intent
- Define a family of algorithms
- Encapsulate each algorithm
- Make algorithms interchangeable within that family
- Allow the algorithm to vary independently from clients that use it

## Problem Solved
Without the Strategy pattern, you might have a class with multiple conditional statements (if-else or switch) to select different algorithms or behaviors. This approach has several drawbacks:
- **Difficult to maintain**: Adding new algorithms requires modifying existing code
- **Violates Open/Closed Principle**: Class is not closed for modification
- **Code duplication**: Similar code scattered across conditional blocks
- **Tight coupling**: Client code is tightly coupled to specific implementations

## Solution
The Strategy pattern solves these problems by:
1. **Extracting algorithms into separate classes** (strategies)
2. **Defining a common interface** for all strategies
3. **Using composition** instead of inheritance
4. **Allowing runtime selection** of algorithms

## Components

### 1. Strategy Interface (`PaymentStrategy.java`)
- Defines the common interface for all concrete strategies
- Declares methods that all payment strategies must implement
- Methods:
  - `pay(double amount)`: Process payment
  - `validate()`: Validate payment credentials
  - `getStrategyName()`: Get the strategy name

### 2. Concrete Strategies
Each concrete strategy implements the Strategy interface with its own algorithm:

#### a. `CreditCardStrategy.java`
- Implements credit card payment processing
- Validates card number (16 digits), CVV (3 digits), and expiry date
- Stores card details: number, CVV, expiry date, cardholder name

#### b. `PayPalStrategy.java`
- Implements PayPal payment processing
- Validates email format and password length
- Simulates API connection and authentication

#### c. `CryptoStrategy.java`
- Implements cryptocurrency payment processing
- Validates wallet address, crypto type, and private key
- Simulates blockchain transaction and confirmations

### 3. Context Class (`ShoppingCart.java`)
- Maintains a reference to a Strategy object
- Uses the Strategy interface to call the algorithm
- Allows switching strategies at runtime via `setPaymentStrategy()`
- Features:
  - Add/remove items
  - Calculate total
  - Process checkout using selected payment strategy
  - Display cart contents

### 4. Demo Class (`StrategyDemo.java`)
- Demonstrates the Strategy pattern in action
- Shows multiple scenarios:
  - Payment with different strategies
  - Runtime strategy switching
  - Invalid payment validation

## Class Diagram

```
┌─────────────────────┐
│  PaymentStrategy    │◄─────────────────┐
│  <<interface>>      │                  │
├─────────────────────┤                  │
│ + pay(amount)       │                  │
│ + validate()        │                  │
│ + getStrategyName() │                  │
└─────────────────────┘                  │
         △                               │
         │                               │
         │ implements                    │
         │                               │
    ┌────┴────┬──────────┬──────────┐   │
    │         │          │          │   │
┌───▼────┐ ┌──▼──────┐ ┌▼─────────┐│   │
│Credit  │ │PayPal   │ │Crypto    ││   │
│Card    │ │Strategy │ │Strategy  ││   │
│Strategy│ │         │ │          ││   │
└────────┘ └─────────┘ └──────────┘│   │
                                    │   │
                        ┌───────────▼───┴────┐
                        │   ShoppingCart     │
                        ├────────────────────┤
                        │ - paymentStrategy  │
                        │ - items: List      │
                        ├────────────────────┤
                        │ + setPaymentStrategy() │
                        │ + addItem()        │
                        │ + checkout()       │
                        └────────────────────┘
```

## How It Works

1. **Client creates a context** (ShoppingCart)
2. **Client creates a concrete strategy** (CreditCardStrategy, PayPalStrategy, etc.)
3. **Client sets the strategy** in the context using `setPaymentStrategy()`
4. **Context delegates** the algorithm execution to the strategy
5. **Strategy can be changed** at runtime without modifying the context

## Implementation Example

```java
// Create shopping cart
ShoppingCart cart = new ShoppingCart();
cart.addItem(new Item("Laptop", 999.99));

// Use Credit Card strategy
PaymentStrategy creditCard = new CreditCardStrategy(
    "1234567890123456",
    "123",
    "12/2025",
    "Hassan Bazzoun"
);
cart.setPaymentStrategy(creditCard);
cart.checkout();

// Switch to PayPal strategy at runtime
PaymentStrategy paypal = new PayPalStrategy(
    "hassan@example.com",
    "password"
);
cart.setPaymentStrategy(paypal);
cart.checkout();
```

## Key Benefits

### 1. **Open/Closed Principle**
- Open for extension (add new strategies)
- Closed for modification (no need to change existing code)

### 2. **Single Responsibility Principle**
- Each strategy class has a single responsibility
- Payment logic is separated from cart logic

### 3. **Runtime Flexibility**
- Strategies can be switched at runtime
- Client can choose the most appropriate algorithm dynamically

### 4. **Eliminates Conditional Statements**
- No need for large if-else or switch statements
- Cleaner, more maintainable code

### 5. **Easy Testing**
- Each strategy can be tested independently
- Mock strategies can be easily created

### 6. **Code Reusability**
- Strategies can be reused across different contexts
- Same PaymentStrategy can be used in different parts of the application

## When to Use

Use the Strategy pattern when:

1. **Multiple related classes differ only in their behavior**
   - You have several classes that do similar things in different ways

2. **You need different variants of an algorithm**
   - You need to use different algorithms and switch between them

3. **You want to avoid exposing complex, algorithm-specific data structures**
   - Hide implementation details of algorithms from clients

4. **A class defines many behaviors in conditional statements**
   - Replace conditional statements with strategy objects

5. **You want to change algorithm at runtime**
   - Dynamic algorithm selection based on context or user input

## Real-World Applications

### 1. **Payment Processing**
- Credit cards, PayPal, cryptocurrency, bank transfers
- Each payment method has different processing logic

### 2. **Sorting Algorithms**
- Quicksort, mergesort, bubble sort
- Choose based on data size and characteristics

### 3. **Compression Algorithms**
- ZIP, RAR, 7z, GZIP
- Different compression strategies for different file types

### 4. **Route Planning**
- Walking, driving, public transport, cycling
- Different navigation algorithms for different transport modes

### 5. **Pricing Strategies**
- Regular price, discount, seasonal pricing, member pricing
- Different pricing algorithms based on customer type or season

### 6. **Data Validation**
- Email validation, phone validation, credit card validation
- Different validation rules for different data types

## Comparison with Other Patterns

### Strategy vs State Pattern
- **Strategy**: Client explicitly chooses the strategy
- **State**: Context changes state automatically based on internal conditions
- **Strategy**: Strategies are usually independent
- **State**: States often know about each other and trigger transitions

### Strategy vs Template Method
- **Strategy**: Uses composition (has-a relationship)
- **Template Method**: Uses inheritance (is-a relationship)
- **Strategy**: More flexible, can switch at runtime
- **Template Method**: Fixed at compile time

### Strategy vs Factory Pattern
- **Strategy**: Defines HOW to do something (algorithm)
- **Factory**: Defines WHAT to create (objects)
- **Strategy**: Often used together with Factory to create strategy objects

## Advantages

1. ✅ **Flexibility**: Easy to switch algorithms at runtime
2. ✅ **Extensibility**: Add new strategies without modifying existing code
3. ✅ **Testability**: Each strategy can be tested independently
4. ✅ **Maintainability**: Changes to one strategy don't affect others
5. ✅ **Reusability**: Strategies can be reused in different contexts
6. ✅ **Clean Code**: Eliminates complex conditional logic

## Disadvantages

1. ❌ **Increased number of classes**: Each strategy requires a new class
2. ❌ **Client awareness**: Client must be aware of different strategies
3. ❌ **Communication overhead**: Strategy and context need to communicate
4. ❌ **Object creation overhead**: Creating strategy objects has a small performance cost

## Best Practices

1. **Use interfaces** for strategy abstraction
2. **Keep strategies stateless** when possible
3. **Use dependency injection** to provide strategies
4. **Consider using enums or factories** to manage strategy creation
5. **Document each strategy's behavior** clearly
6. **Ensure strategies are interchangeable** without side effects
7. **Use meaningful names** for strategy classes

## Running the Demo

```bash
# Compile
javac com/designpatterns/behavioral/strategy/*.java

# Run
java com.designpatterns.behavioral.strategy.StrategyDemo
```

## Expected Output

The demo will show:
1. Multiple payment scenarios with different strategies
2. Runtime strategy switching
3. Payment validation
4. Successful and failed payment processing

## Extending the Pattern

You can easily add new payment strategies:

```java
public class ApplePayStrategy implements PaymentStrategy {
    private String appleId;
    private String deviceId;

    @Override
    public void pay(double amount) {
        // Apple Pay specific implementation
    }

    @Override
    public boolean validate() {
        // Apple Pay specific validation
    }

    @Override
    public String getStrategyName() {
        return "Apple Pay";
    }
}
```

## Conclusion

The Strategy pattern is a powerful tool for:
- Managing families of related algorithms
- Promoting code reusability and maintainability
- Following SOLID principles
- Creating flexible, extensible applications

By encapsulating algorithms in separate classes, the Strategy pattern makes your code more modular, testable, and easier to understand.

## References

- **Design Patterns: Elements of Reusable Object-Oriented Software** by Gang of Four
- **Head First Design Patterns** by Freeman & Freeman
- **Refactoring: Improving the Design of Existing Code** by Martin Fowler

---

**Pattern Type**: Behavioral
**Complexity**: ⭐⭐ (Medium)
**Popularity**: ⭐⭐⭐⭐⭐ (Very High)
