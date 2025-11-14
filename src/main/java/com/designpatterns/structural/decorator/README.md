# Decorator Design Pattern - Coffee Shop Example

## Overview

The **Decorator Pattern** is a structural design pattern that allows you to add new functionality to objects dynamically by wrapping them in decorator objects. It provides a flexible alternative to subclassing for extending functionality while adhering to the Open/Closed Principle.

**Author:** Hassan Bazzoun

---

## Intent

- Attach additional responsibilities to an object dynamically
- Provide a flexible alternative to subclassing for extending functionality
- Allow behavior to be added to individual objects without affecting other objects of the same class
- Follow the Single Responsibility Principle by dividing functionality between classes with unique areas of concern

---

## Problem

Imagine you're building a coffee shop ordering system. Customers can order:
- A simple coffee (base)
- Coffee with milk
- Coffee with sugar
- Coffee with whipped cream
- Any combination of the above

### Naive Approach (Subclassing)

You could create a subclass for every combination:
- `SimpleCoffee`
- `CoffeeWithMilk`
- `CoffeeWithSugar`
- `CoffeeWithMilkAndSugar`
- `CoffeeWithMilkAndWhip`
- `CoffeeWithSugarAndWhip`
- `CoffeeWithMilkAndSugarAndWhip`

**Problems with this approach:**
1. **Combinatorial explosion** - With n additions, you need 2^n classes
2. **Rigid structure** - Can't add features at runtime
3. **Code duplication** - Similar logic repeated across classes
4. **Hard to maintain** - Adding a new topping requires many new classes

### Solution: Decorator Pattern

Instead of creating a class for every combination, create decorator classes that can wrap the base coffee and each other:
```
SimpleCoffee → MilkDecorator → SugarDecorator → WhipDecorator
```

---

## Structure

### Class Diagram

```
┌─────────────────┐
│     Coffee      │ (Interface)
├─────────────────┤
│ + getDescription(): String │
│ + getCost(): double        │
└─────────────────┘
        △
        │ implements
        ├──────────────────────────────────┐
        │                                  │
┌───────────────┐                 ┌────────────────────┐
│ SimpleCoffee  │                 │ CoffeeDecorator    │ (Abstract)
├───────────────┤                 ├────────────────────┤
│ + getDescription() │            │ - decoratedCoffee: Coffee │
│ + getCost()        │            │ + CoffeeDecorator(Coffee) │
└───────────────┘                 │ + getDescription()        │
                                  │ + getCost()               │
                                  └────────────────────┘
                                           △
                                           │ extends
                      ┌────────────────────┼────────────────────┐
                      │                    │                    │
              ┌───────────────┐   ┌────────────────┐  ┌─────────────────┐
              │ MilkDecorator │   │ SugarDecorator │  │  WhipDecorator  │
              ├───────────────┤   ├────────────────┤  ├─────────────────┤
              │ + getCost()   │   │ + getCost()    │  │ + getCost()     │
              │   +$0.50      │   │   +$0.20       │  │   +$0.70        │
              └───────────────┘   └────────────────┘  └─────────────────┘
```

### Participants

1. **Component (Coffee)**: Interface that defines operations for objects that can have responsibilities added to them dynamically

2. **ConcreteComponent (SimpleCoffee)**: The base object to which additional responsibilities can be attached

3. **Decorator (CoffeeDecorator)**: Abstract class that implements the Component interface and maintains a reference to a Component object

4. **ConcreteDecorators (MilkDecorator, SugarDecorator, WhipDecorator)**: Add responsibilities to the component by extending the Decorator class

---

## Implementation Details

### File Structure

```
com.designpatterns.structural.decorator/
├── Coffee.java              # Component interface
├── SimpleCoffee.java        # Concrete component
├── CoffeeDecorator.java     # Base decorator (abstract)
├── MilkDecorator.java       # Concrete decorator (+$0.50)
├── SugarDecorator.java      # Concrete decorator (+$0.20)
├── WhipDecorator.java       # Concrete decorator (+$0.70)
├── DecoratorDemo.java       # Demonstration
└── README.md                # This file
```

### Component Interface (Coffee)

```java
public interface Coffee {
    String getDescription();
    double getCost();
}
```

Defines the contract that both the base component and decorators must follow.

### Concrete Component (SimpleCoffee)

```java
public class SimpleCoffee implements Coffee {
    public String getDescription() {
        return "Simple Coffee";
    }

    public double getCost() {
        return 2.00;
    }
}
```

The base coffee with no additions - costs $2.00.

### Base Decorator (CoffeeDecorator)

```java
public abstract class CoffeeDecorator implements Coffee {
    protected Coffee decoratedCoffee;

    public CoffeeDecorator(Coffee coffee) {
        this.decoratedCoffee = coffee;
    }

    public String getDescription() {
        return decoratedCoffee.getDescription();
    }

    public double getCost() {
        return decoratedCoffee.getCost();
    }
}
```

Key aspects:
- Implements the same interface as the component
- Maintains a reference to a Coffee object
- Delegates calls to the wrapped object
- Allows subclasses to extend behavior

### Concrete Decorators

Each decorator adds its own cost and description:

- **MilkDecorator**: +$0.50, adds ", Milk"
- **SugarDecorator**: +$0.20, adds ", Sugar"
- **WhipDecorator**: +$0.70, adds ", Whipped Cream"

---

## Usage Examples

### Example 1: Simple Coffee
```java
Coffee coffee = new SimpleCoffee();
// Description: "Simple Coffee"
// Cost: $2.00
```

### Example 2: Coffee with Milk
```java
Coffee coffee = new SimpleCoffee();
coffee = new MilkDecorator(coffee);
// Description: "Simple Coffee, Milk"
// Cost: $2.50
```

### Example 3: Coffee with Milk and Sugar
```java
Coffee coffee = new SimpleCoffee();
coffee = new MilkDecorator(coffee);
coffee = new SugarDecorator(coffee);
// Description: "Simple Coffee, Milk, Sugar"
// Cost: $2.70
```

### Example 4: Deluxe Coffee (All Additions)
```java
Coffee coffee = new SimpleCoffee();
coffee = new MilkDecorator(coffee);
coffee = new SugarDecorator(coffee);
coffee = new WhipDecorator(coffee);
// Description: "Simple Coffee, Milk, Sugar, Whipped Cream"
// Cost: $3.40
```

### Example 5: Double Sugar
```java
Coffee coffee = new SimpleCoffee();
coffee = new MilkDecorator(coffee);
coffee = new SugarDecorator(coffee);
coffee = new SugarDecorator(coffee);  // Adding sugar twice
// Description: "Simple Coffee, Milk, Sugar, Sugar"
// Cost: $2.90
```

---

## Running the Demo

### Compile
```bash
javac com/designpatterns/structural/decorator/*.java
```

### Run
```bash
java com.designpatterns.structural.decorator.DecoratorDemo
```

### Expected Output
```
=== Welcome to the Coffee Shop ===

Demonstrating the Decorator Design Pattern

--- Order 1: Basic Coffee ---
Description: Simple Coffee
Total Cost: $2.00

--- Order 2: Coffee with Milk ---
Description: Simple Coffee, Milk
Total Cost: $2.50

--- Order 3: Coffee with Milk and Sugar ---
Description: Simple Coffee, Milk, Sugar
Total Cost: $2.70

--- Order 4: Deluxe Coffee (Milk, Sugar, Whipped Cream) ---
Description: Simple Coffee, Milk, Sugar, Whipped Cream
Total Cost: $3.40

[... more examples ...]
```

---

## Key Benefits

### 1. **Flexibility**
Add or remove responsibilities at runtime without changing the object's class.

### 2. **Open/Closed Principle**
Classes are open for extension (new decorators) but closed for modification (existing code unchanged).

### 3. **Single Responsibility**
Each decorator has one specific responsibility (adding milk, sugar, etc.).

### 4. **Composition over Inheritance**
Achieves functionality extension through object composition rather than class inheritance.

### 5. **Avoid Class Explosion**
Instead of n! subclasses for n features, you need only n decorator classes.

---

## Real-World Applications

### 1. Java I/O Streams
```java
BufferedReader reader = new BufferedReader(
    new InputStreamReader(
        new FileInputStream("file.txt")
    )
);
```
Each wrapper adds functionality: file reading, character conversion, buffering.

### 2. GUI Components
Adding scrollbars, borders, or shadows to UI components dynamically.

### 3. Web Frameworks
Middleware in Express.js, Django, or Spring that wraps request/response objects.

### 4. Data Compression & Encryption
Wrapping data streams with compression or encryption layers.

### 5. Logging & Monitoring
Adding logging decorators to service calls without modifying the service.

---

## When to Use

✅ **Use the Decorator Pattern when:**
- You need to add responsibilities to objects dynamically and transparently
- Extension by subclassing is impractical (too many combinations)
- You want to add features without affecting other objects
- You need to be able to withdraw responsibilities later

❌ **Don't use when:**
- The number of possible combinations is small and fixed
- Simple inheritance suffices
- Object identity is important (decorators create new objects)
- You need to modify the core behavior rather than extend it

---

## Design Principles Applied

1. **Open/Closed Principle**: Open for extension (new decorators), closed for modification (existing classes)

2. **Single Responsibility Principle**: Each decorator has one reason to change (its specific addition)

3. **Dependency Inversion Principle**: Both components and decorators depend on the Coffee abstraction

4. **Composition over Inheritance**: Achieves code reuse through object composition

---

## Comparison with Other Patterns

### Decorator vs. Adapter
- **Decorator**: Adds new responsibilities, keeps interface the same
- **Adapter**: Changes the interface to match what the client expects

### Decorator vs. Proxy
- **Decorator**: Adds functionality, client is aware of decoration
- **Proxy**: Controls access, client thinks it's talking to the real object

### Decorator vs. Strategy
- **Decorator**: Changes object's skin (external behavior)
- **Strategy**: Changes object's guts (internal algorithm)

---

## Potential Drawbacks

1. **Complexity**: Many small objects that can be hard to understand
2. **Identity**: Decorated object isn't identical to the original
3. **Order Dependency**: Sometimes the order of decorators matters
4. **Configuration**: Setting up decorators requires more code than simple subclassing

---

## Extending the Example

### Adding New Decorators
```java
public class CaramelDecorator extends CoffeeDecorator {
    public CaramelDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return decoratedCoffee.getDescription() + ", Caramel";
    }

    @Override
    public double getCost() {
        return decoratedCoffee.getCost() + 0.60;
    }
}
```

### Adding Size Options
```java
public class LargeSizeDecorator extends CoffeeDecorator {
    public LargeSizeDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return "Large " + decoratedCoffee.getDescription();
    }

    @Override
    public double getCost() {
        return decoratedCoffee.getCost() + 1.00;
    }
}
```

---

## Conclusion

The Decorator pattern provides a powerful and flexible way to extend object functionality at runtime. In this coffee shop example, we demonstrated how decorators allow customers to customize their coffee orders with any combination of additions without requiring a separate class for each combination.

The pattern promotes clean, maintainable code by:
- Separating concerns into individual decorator classes
- Allowing easy addition of new features
- Keeping the core component simple and focused
- Enabling flexible composition of behaviors

This makes it ideal for scenarios where objects need varied combinations of features that can be mixed and matched dynamically.

---

## References

- **Design Patterns: Elements of Reusable Object-Oriented Software** by Gang of Four
- **Head First Design Patterns** by Freeman & Freeman
- **Effective Java** by Joshua Bloch (Item 18: Favor composition over inheritance)

---

**Implementation by Hassan Bazzoun**
