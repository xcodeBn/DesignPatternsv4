# State Design Pattern

## Overview
The State design pattern is a behavioral design pattern that allows an object to alter its behavior when its internal state changes. The object will appear to change its class. This pattern is particularly useful when an object's behavior depends on its state, and it must change its behavior at runtime depending on that state.

**Author:** Hassan Bazzoun

## Intent
- Allow an object to change its behavior when its internal state changes
- Encapsulate state-specific behavior in separate state classes
- Eliminate complex conditional statements (if-else, switch-case) based on object state
- Make state transitions explicit and manageable

## Problem Statement
Consider a vending machine that needs to:
- Accept money when idle
- Reject money when out of stock
- Dispense products only after payment
- Handle refunds during certain states
- Prevent certain operations during dispensing

Without the State pattern, you would need complex conditional logic throughout the code to check the current state before performing each operation. This leads to:
- Difficult-to-maintain code with nested conditionals
- Violation of Single Responsibility Principle
- Hard-to-extend code when new states are needed
- Scattered state-transition logic

## Solution
The State pattern solves these problems by:
1. Creating separate classes for each state
2. Encapsulating state-specific behavior in these classes
3. Delegating state-dependent operations to the current state object
4. Making state transitions by changing the current state object

## Components

### 1. State Interface (`State.java`)
Defines the interface for all concrete states. Each method represents an action that can be performed in any state.

```java
public interface State {
    void insertMoney(int amount);
    void selectProduct();
    void dispenseProduct();
    void cancelRequest();
    String getStateName();
}
```

### 2. Concrete States
Each concrete state implements the State interface and provides state-specific behavior:

#### a. IdleState (`IdleState.java`)
- **When:** Vending machine is ready and waiting for customer interaction
- **Allowed Operations:**
  - Insert money (transitions to HasMoneyState)
- **Blocked Operations:**
  - Select product (no money inserted)
  - Dispense (no money/selection)

#### b. HasMoneyState (`HasMoneyState.java`)
- **When:** Customer has inserted money
- **Allowed Operations:**
  - Insert additional money (stays in HasMoneyState)
  - Select product (transitions to DispensingState if sufficient funds)
  - Cancel request (refund and transition to IdleState)
- **Behavior:**
  - Validates sufficient funds
  - Calculates and returns change
  - Checks stock availability

#### c. DispensingState (`DispensingState.java`)
- **When:** Product is being dispensed
- **Allowed Operations:**
  - Dispense product (transitions to IdleState or OutOfStockState)
- **Blocked Operations:**
  - Insert money (machine is busy)
  - Select product (already selected)
  - Cancel (too late)

#### d. OutOfStockState (`OutOfStockState.java`)
- **When:** No products available
- **Allowed Operations:**
  - None (machine cannot operate)
- **Blocked Operations:**
  - All operations return appropriate messages
- **Exit Condition:**
  - Only restocking can transition out of this state

### 3. Context (`VendingMachine.java`)
- Maintains a reference to the current state
- Delegates all state-dependent operations to the current state object
- Provides methods for state transitions
- Maintains vending machine properties (product count, price, balance)

### 4. Client (`StateDemo.java`)
- Creates and uses the VendingMachine
- Demonstrates various state transitions
- Shows how behavior changes based on state

## Class Diagram

```
┌─────────────────────────┐
│      <<interface>>      │
│         State           │
├─────────────────────────┤
│ + insertMoney()         │
│ + selectProduct()       │
│ + dispenseProduct()     │
│ + cancelRequest()       │
│ + getStateName()        │
└───────────┬─────────────┘
            │
            │ implements
            │
    ┌───────┴───────┬────────────┬──────────────┐
    │               │            │              │
┌───▼────┐  ┌──────▼──────┐ ┌──▼────────┐ ┌───▼─────────┐
│ Idle   │  │  HasMoney   │ │Dispensing │ │ OutOfStock  │
│ State  │  │    State    │ │  State    │ │   State     │
└────────┘  └─────────────┘ └───────────┘ └─────────────┘
                    ▲
                    │ has-a
                    │
         ┌──────────┴───────────┐
         │   VendingMachine     │
         ├──────────────────────┤
         │ - currentState       │
         │ - idleState          │
         │ - hasMoneyState      │
         │ - dispensingState    │
         │ - outOfStockState    │
         ├──────────────────────┤
         │ + insertMoney()      │
         │ + selectProduct()    │
         │ + dispenseProduct()  │
         │ + cancelRequest()    │
         │ + restock()          │
         └──────────────────────┘
```

## State Transition Diagram

```
                    ┌─────────────────┐
         ┌─────────►│   OutOfStock    │◄──────┐
         │          └────────┬────────┘       │
         │                   │ restock()      │
         │                   ▼                │
         │          ┌─────────────────┐       │ count = 0
         │    ┌────►│      Idle       │       │
         │    │     └────────┬────────┘       │
         │    │              │                │
         │    │              │ insertMoney()  │
         │    │              ▼                │
         │    │     ┌─────────────────┐       │
         │    │     │    HasMoney     │       │
         │    │     └────────┬────────┘       │
         │    │              │                │
         │    │ cancel()     │ selectProduct()│
         │    │              │ (if sufficient)│
         │    │              ▼                │
         │    │     ┌─────────────────┐       │
         │    └─────│   Dispensing    │───────┘
         │          └─────────────────┘
         │                   │
         └───────────────────┘
              dispense() (if count > 0)
```

## How It Works

1. **Initialization:**
   ```java
   VendingMachine machine = new VendingMachine(5, 10);
   // Creates machine with 5 products at $10 each
   // Initial state: IdleState
   ```

2. **State Transition Example:**
   ```java
   machine.insertMoney(10);
   // IdleState handles this by:
   //   - Accepting the money
   //   - Updating balance
   //   - Transitioning to HasMoneyState

   machine.selectProduct();
   // HasMoneyState handles this by:
   //   - Checking if balance >= price
   //   - Calculating change
   //   - Transitioning to DispensingState

   machine.dispenseProduct();
   // DispensingState handles this by:
   //   - Dispensing the product
   //   - Decrementing stock
   //   - Transitioning to IdleState or OutOfStockState
   ```

## Key Benefits

### 1. Eliminates Conditional Logic
**Without State Pattern:**
```java
void insertMoney(int amount) {
    if (state == IDLE) {
        // Handle idle state
    } else if (state == HAS_MONEY) {
        // Handle has money state
    } else if (state == DISPENSING) {
        // Handle dispensing state
    } else if (state == OUT_OF_STOCK) {
        // Handle out of stock state
    }
}
```

**With State Pattern:**
```java
void insertMoney(int amount) {
    currentState.insertMoney(amount); // Delegated to current state
}
```

### 2. Single Responsibility Principle
Each state class has a single responsibility: handling operations in that specific state.

### 3. Open/Closed Principle
New states can be added without modifying existing state classes or context.

### 4. Explicit State Transitions
State changes are explicit and tracked in the state classes themselves.

### 5. Easier Testing
Each state can be tested independently with its specific behavior.

## Real-World Applications

1. **Vending Machines** - Different behaviors based on stock, payment status
2. **Document Workflows** - Draft, Review, Approved, Published states
3. **TCP Connections** - Established, Listen, Closed states
4. **Order Processing** - New, Processing, Shipped, Delivered, Cancelled
5. **Media Players** - Playing, Paused, Stopped states
6. **Game Characters** - Different behaviors when standing, running, jumping
7. **Elevator Systems** - Moving Up, Moving Down, Stopped, Maintenance

## When to Use

Use the State pattern when:
- An object's behavior depends on its state and must change at runtime
- Operations have large, multipart conditional statements based on state
- State-specific behavior needs to be isolated
- State transitions need to be explicit and manageable
- You want to avoid duplicate code across similar states

## When Not to Use

Avoid the State pattern when:
- The number of states is fixed and rarely changes
- State transitions are very simple
- The overhead of creating multiple classes is not justified
- State-specific behavior is minimal

## Running the Demo

```bash
# Compile the code
javac com/designpatterns/behavioral/state/*.java

# Run the demo
java com.designpatterns.behavioral.state.StateDemo
```

## Expected Output

The demo demonstrates various scenarios:
1. **Successful Purchase** - Complete transaction flow
2. **Insufficient Funds** - Adding more money to complete purchase
3. **Transaction Cancellation** - Refunding money
4. **Multiple Money Insertions** - Accumulating balance and getting change
5. **Invalid Operations** - Attempting operations in wrong states
6. **Running Out of Stock** - Automatic state transition
7. **Restocking** - Returning machine to operational state
8. **Dispensing State** - Operations blocked during dispensing

## Comparison with Strategy Pattern

While State and Strategy patterns have similar structures, they differ in intent:

| Aspect | State Pattern | Strategy Pattern |
|--------|---------------|------------------|
| **Intent** | Change behavior based on internal state | Choose algorithm at runtime |
| **Who changes** | Object changes its own state | Client selects strategy |
| **Awareness** | States know about each other (transitions) | Strategies are independent |
| **Purpose** | Model state-dependent behavior | Encapsulate interchangeable algorithms |

## Related Patterns

- **Strategy Pattern** - Similar structure, different intent
- **Flyweight Pattern** - States can be implemented as flyweights if they don't have instance variables
- **Singleton Pattern** - State objects can be singletons if they're stateless

## Best Practices

1. **Immutable State Objects** - If states don't have instance variables, make them singletons
2. **State Factory** - Use a factory to create and manage state objects
3. **State Enum** - Consider using enums for simple states
4. **Logging** - Log state transitions for debugging
5. **Thread Safety** - Ensure state transitions are thread-safe in concurrent environments

## Conclusion

The State design pattern is a powerful tool for managing state-dependent behavior. By encapsulating state-specific logic in separate classes, it makes code more maintainable, testable, and extensible. The vending machine example demonstrates how complex state-based behavior can be elegantly managed using this pattern.

---

**Pattern Category:** Behavioral
**Complexity:** Medium
**Popularity:** High
**Author:** Hassan Bazzoun
