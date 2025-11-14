# Factory Method Pattern

## What is it?

The Factory Method pattern provides an **interface for creating objects** but lets **subclasses or a factory class decide which class to instantiate**. It encapsulates object creation logic in one place.

Think of it like ordering food: You tell the waiter "I want pasta" (specify the type), and the kitchen (factory) prepares the specific type of pasta. You don't need to know the recipe or cooking process.

## Why do we need it?

### Problem it Solves

Imagine you're building an e-commerce system that accepts multiple payment methods. Without Factory pattern:

```java
// BAD: Client code knows too much about concrete classes
if (paymentType.equals("credit_card")) {
    Payment p = new CreditCardPayment(card, cvv, ...);
} else if (paymentType.equals("paypal")) {
    Payment p = new PayPalPayment(email, password);
} else if (paymentType.equals("crypto")) {
    Payment p = new CryptocurrencyPayment(wallet, type);
}
// Adding new payment method requires changing this code everywhere!
```

**Problems:**
- **Tight coupling** - Client code knows about all concrete classes
- **Hard to maintain** - Changes require modifying multiple places
- **Violates Open/Closed Principle** - Can't add new types without modifying existing code
- **Code duplication** - Same if-else logic repeated everywhere

### Solution with Factory Pattern

```java
// GOOD: Client code just asks factory for what it needs
Payment payment = PaymentFactory.createPayment(PaymentType.CREDIT_CARD, credentials);
payment.processPayment(amount);

// Adding new payment method only requires changing the factory!
```

**Benefits:**
- **Loose coupling** - Client only knows about Payment interface
- **Single Responsibility** - Factory handles creation, client handles usage
- **Easy to extend** - Add new payment types without changing client code
- **Centralized logic** - All creation logic in one place

## How does it work?

### Key Components

1. **Product Interface** (`Payment`) - Defines what all products can do
2. **Concrete Products** (`CreditCardPayment`, `PayPalPayment`, etc.) - Specific implementations
3. **Factory** (`PaymentFactory`) - Creates and returns appropriate product
4. **Client** - Uses factory to get products, doesn't instantiate directly

### Structure

```
┌──────────────┐
│    Client    │
└──────┬───────┘
       │ uses
       ▼
┌──────────────────┐      creates      ┌─────────────┐
│ PaymentFactory   │─────────────────→│   Payment   │ (interface)
└──────────────────┘                   └──────┬──────┘
                                              │ implements
                                 ┌────────────┼────────────┐
                                 ▼            ▼            ▼
                         ┌──────────┐  ┌──────────┐  ┌──────────┐
                         │CreditCard│  │  PayPal  │  │  Crypto  │
                         └──────────┘  └──────────┘  └──────────┘
```

## Real-World Examples

### In This Repository

We demonstrate a **Payment Processing System** with multiple payment methods:

```java
// Factory creates the right payment object
Payment payment = PaymentFactory.createPayment(
    PaymentType.CREDIT_CARD,
    "4532123456789012",
    "John Doe",
    "123",
    "12/25"
);

// Client uses the payment without knowing its concrete type
payment.processPayment(299.99);
```

**Supported Payment Methods:**
- **Credit Card** - Traditional card payments
- **PayPal** - Online payment platform
- **Cryptocurrency** - Bitcoin, Ethereum, etc.

### In Real Applications

**Web Frameworks:**
```java
// Spring Framework uses factories extensively
BeanFactory factory = new XmlBeanFactory(new FileSystemResource("beans.xml"));
MyBean bean = (MyBean) factory.getBean("myBean");
```

**Database Connections:**
```java
// JDBC DriverManager is a factory
Connection conn = DriverManager.getConnection(url, user, password);
// Returns different Connection implementations based on driver
```

**Document Parsers:**
```java
// Creates different parser types (DOM, SAX, etc.)
DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
DocumentBuilder builder = factory.newDocumentBuilder();
```

**UI Components:**
```java
// Creates platform-specific UI components
Button button = UIFactory.createButton();
// Returns WindowsButton or MacButton based on OS
```

## When to Use

### Use Factory Method When:
✅ You don't know beforehand exact types of objects you'll need
✅ Object creation logic is complex or varies
✅ You want to provide a library/framework where users can extend object types
✅ You want to centralize object creation logic
✅ You need to decouple client code from concrete classes

### DON'T Use Factory Method When:
❌ You only have one type of object to create
❌ Object creation is simple (just `new ClassName()`)
❌ The extra abstraction adds unnecessary complexity
❌ You're unlikely to add new types in the future

## Advantages

1. **Loose Coupling** - Client depends on interface, not concrete classes
2. **Single Responsibility** - Creation logic separated from business logic
3. **Open/Closed Principle** - Open for extension, closed for modification
4. **Easy Testing** - Can easily mock or stub factory in tests
5. **Flexibility** - Easy to add new product types

## Disadvantages

1. **Complexity** - Adds extra classes/interfaces
2. **Indirection** - One more layer between client and object
3. **Overkill** - For simple cases, might be over-engineering

## Common Variations

### 1. Simple Factory (What we use)

```java
public class PaymentFactory {
    public static Payment createPayment(PaymentType type, ...) {
        switch(type) {
            case CREDIT_CARD: return new CreditCardPayment(...);
            case PAYPAL: return new PayPalPayment(...);
            // ...
        }
    }
}
```

**When to use:** When you have a single factory that creates different products.

### 2. Factory Method (Traditional GoF)

```java
public abstract class PaymentProcessor {
    // Factory method
    protected abstract Payment createPayment();

    public void processCheckout(double amount) {
        Payment payment = createPayment(); // Subclass decides which type
        payment.processPayment(amount);
    }
}

public class CreditCardProcessor extends PaymentProcessor {
    protected Payment createPayment() {
        return new CreditCardPayment(...);
    }
}
```

**When to use:** When subclasses should decide which class to instantiate.

### 3. Static Factory Methods (Joshua Bloch)

```java
public class Payment {
    public static Payment creditCard(...) {
        return new CreditCardPayment(...);
    }

    public static Payment paypal(...) {
        return new PayPalPayment(...);
    }
}

// Usage
Payment payment = Payment.creditCard(...);
```

**When to use:** For better readability and named constructors.

## Best Practices

### 1. Use Enums for Type Safety

```java
public enum PaymentType {
    CREDIT_CARD, PAYPAL, CRYPTOCURRENCY
}

// Type-safe!
Payment p = PaymentFactory.createPayment(PaymentType.CREDIT_CARD, ...);
```

### 2. Provide Convenience Methods

```java
// Instead of just generic createPayment(...)
// Also provide specific methods for better IDE support
public static Payment createCreditCardPayment(String card, String name, ...) {
    return new CreditCardPayment(card, name, ...);
}
```

### 3. Validate Input

```java
if (credentials.length < 4) {
    throw new IllegalArgumentException("Credit card requires 4 parameters");
}
```

### 4. Document Factory Methods

```java
/**
 * Creates a payment object based on type.
 * @param type Payment type (CREDIT_CARD, PAYPAL, CRYPTOCURRENCY)
 * @param credentials Credentials required for the payment type
 * @return Payment object
 * @throws IllegalArgumentException if credentials are invalid
 */
public static Payment createPayment(PaymentType type, String... credentials) {
    // ...
}
```

## Testing with Factory Pattern

The factory pattern makes testing easier:

```java
@Test
public void testCreditCardPayment() {
    // Easy to create test objects
    Payment payment = PaymentFactory.createCreditCardPayment(
        "4532123456789012",
        "Test User",
        "123",
        "12/25"
    );

    // Test payment processing
    assertDoesNotThrow(() -> payment.processPayment(100.0));
}

@Test
public void testInvalidPaymentType() {
    // Easy to test error cases
    assertThrows(IllegalArgumentException.class, () ->
        PaymentFactory.createPayment(null, "invalid")
    );
}
```

## Extending the Pattern

### Adding a New Payment Method

To add "Google Pay" support:

**Step 1:** Create new class implementing Payment
```java
public class GooglePayPayment implements Payment {
    public void processPayment(double amount) { ... }
    public void refund(String txId, double amount) { ... }
    public String getPaymentMethod() { return "Google Pay"; }
}
```

**Step 2:** Add to enum
```java
public enum PaymentType {
    CREDIT_CARD, PAYPAL, CRYPTOCURRENCY, GOOGLE_PAY // Added
}
```

**Step 3:** Add to factory
```java
case GOOGLE_PAY:
    return new GooglePayPayment(credentials[0]);
```

**That's it!** Client code doesn't need to change.

## Running the Example

```bash
# Run the Factory Method pattern demonstration
./gradlew runFactory
```

This will show you:
- How factory creates different payment objects
- Real-world checkout scenario
- Extensibility demonstration
- Benefits of centralized object creation

## Related Patterns

- **Abstract Factory** - Factory of factories (next pattern!)
- **Prototype** - Alternative creation pattern using cloning
- **Singleton** - Factory can ensure singleton instances
- **Builder** - Alternative for complex object creation

## Key Takeaways

1. **Decouple Creation from Usage** - Client doesn't instantiate directly
2. **Centralize Creation Logic** - All in one factory class
3. **Easy to Extend** - Add new types without changing client code
4. **Type Safety** - Use enums instead of strings
5. **Real-World Ready** - Payment processing is a perfect use case

## Common Interview Questions

**Q: What's the difference between Factory Method and Abstract Factory?**
A: Factory Method creates ONE type of product; Abstract Factory creates FAMILIES of related products.

**Q: When would you use Factory instead of just 'new'?**
A: When you don't know the exact class to instantiate at compile time, or when you want to centralize creation logic.

**Q: Is Factory pattern still relevant in 2025?**
A: Absolutely! It's used in Spring, JDBC, logging frameworks, and anywhere you need flexible object creation.

---

**Author:** Hassan Bazzoun
**Pattern Category:** Creational
**Difficulty Level:** Beginner ⭐⭐
