# Template Method Pattern

## Category: Behavioral Pattern

### Author: Hassan Bazzoun

---

## What is the Template Method Pattern?

The **Template Method Pattern** defines the skeleton of an algorithm in a base class, but lets subclasses override specific steps of the algorithm without changing its overall structure.

Think of it like a recipe template:
- The **steps** are defined (read ingredients, prepare, cook, serve)
- The **order** is fixed and cannot be changed
- But the **implementation** of each step can vary (different ingredients, cooking methods, etc.)

### Real-World Analogy

Imagine a coffee shop that makes different beverages (coffee, tea, hot chocolate):

1. **Boil water** (same for all)
2. **Brew the beverage** (different: steep tea vs brew coffee)
3. **Pour into cup** (same for all)
4. **Add condiments** (different: sugar for tea, milk for coffee)

The **template** is the sequence of steps. The **specific implementation** of brewing and adding condiments varies, but the overall process remains the same.

---

## Problem It Solves

### Without Template Method:

```java
class CSVProcessor {
    public void processCSV() {
        readCSV();
        parseCSV();
        validateCSV();
        outputCSV();
    }
}

class JSONProcessor {
    public void processJSON() {
        readJSON();
        parseJSON();
        validateJSON();
        outputJSON();
    }
}

// Problem: Code duplication and no shared structure
```

**Issues:**
- Duplicate algorithm structure across multiple classes
- Difficult to maintain consistency when the algorithm changes
- No way to enforce the sequence of steps
- Hard to add new formats without duplicating code

### With Template Method:

```java
abstract class DataProcessor {
    // Template Method - defines the algorithm skeleton
    public final void processData() {
        readData();
        parseData();
        validateData();
        outputData();
    }

    // Steps to be implemented by subclasses
    protected abstract void readData();
    protected abstract void parseData();
    protected abstract void outputData();

    // Optional hook with default implementation
    protected void validateData() {
        // Default validation
    }
}

class CSVProcessor extends DataProcessor {
    protected void readData() { /* CSV-specific */ }
    protected void parseData() { /* CSV-specific */ }
    protected void outputData() { /* CSV-specific */ }
}
```

**Benefits:**
- Algorithm structure is defined once in the base class
- Consistent process across all implementations
- Easy to add new formats by extending the base class
- Hook methods provide optional customization points

---

## Structure

```
┌─────────────────────────────┐
│   AbstractClass             │
├─────────────────────────────┤
│ + templateMethod() [final]  │  ← Defines algorithm skeleton
│ # primitiveOp1() [abstract] │  ← Must be implemented
│ # primitiveOp2() [abstract] │  ← Must be implemented
│ # hook()                    │  ← Optional override
└─────────────────────────────┘
            △
            │ extends
            │
┌───────────┴────────────┐
│                        │
│  ConcreteClass1        │  ConcreteClass2
│  + primitiveOp1()      │  + primitiveOp1()
│  + primitiveOp2()      │  + primitiveOp2()
│  + hook() [optional]   │
```

### Key Components:

1. **Abstract Class (DataProcessor)**
   - Defines the template method (algorithm skeleton)
   - Declares abstract primitive operations
   - May provide hook methods with default implementations

2. **Template Method (processData)**
   - Usually declared as `final` to prevent overriding
   - Calls primitive operations in a specific sequence
   - Controls the overall algorithm flow

3. **Primitive Operations (readData, parseData, etc.)**
   - Abstract methods that subclasses must implement
   - Provide specific behavior for each step

4. **Hook Methods (requiresTransformation, transformData)**
   - Optional methods with default implementations
   - Subclasses can override to add custom behavior
   - Provide extension points without requiring implementation

5. **Concrete Classes (CSVDataProcessor, JSONDataProcessor, XMLDataProcessor)**
   - Implement all abstract primitive operations
   - Optionally override hook methods
   - Inherit the template method from base class

---

## Our Implementation: Data Processing Pipeline

In our example, we demonstrate the Template Method pattern with a data processing system that handles multiple formats:

### The Template (Algorithm Skeleton):
```
1. Read data from source
2. Parse data into records
3. Validate data
4. Transform data (optional hook)
5. Generate output
```

### Implementations:

#### 1. **CSV Data Processor**
- Reads comma-separated values
- Parses by splitting on commas
- Validates numeric values
- No transformation
- Outputs CSV format

#### 2. **JSON Data Processor**
- Reads JSON formatted data
- Parses JSON objects
- Validates IDs and values
- **Transforms** by converting names to uppercase
- Outputs JSON format

#### 3. **XML Data Processor**
- Reads XML formatted data
- Parses XML elements
- Validates structure and values
- **Transforms** by adding ID prefixes
- Outputs XML format

---

## When to Use Template Method

### ✅ Use When:

1. **Multiple classes have similar algorithms** with varying steps
   - Example: Different report generators with same structure

2. **You want to avoid code duplication** in similar algorithms
   - Example: Data import/export for different formats

3. **You need to control the algorithm's structure**
   - Example: Testing frameworks (setup → test → teardown)

4. **You want to provide extension points** without changing the algorithm
   - Example: Build pipelines with customizable steps

5. **You have an invariant part** and a variant part of an algorithm
   - Invariant: The sequence of steps
   - Variant: The implementation of each step

### ❌ Don't Use When:

1. **The algorithm steps vary significantly** between implementations
   - Different algorithms entirely, not just different implementations

2. **You need to dynamically change the algorithm** at runtime
   - Use Strategy pattern instead

3. **There's only one implementation** of the algorithm
   - Unnecessary abstraction

4. **Subclasses need to change the algorithm's structure**
   - Template Method enforces a fixed structure

---

## Template Method vs Strategy Pattern

Both patterns deal with algorithms, but they're used differently:

### Template Method:
- **Inheritance-based**
- Algorithm structure is **fixed** in base class
- Subclasses override **specific steps**
- Compile-time selection (inheritance)
- Use when: Algorithm structure is same, steps vary

```java
abstract class Algorithm {
    final void execute() {
        step1();
        step2(); // Different in subclasses
    }
    abstract void step2();
}
```

### Strategy:
- **Composition-based**
- **Entire algorithm** can be swapped
- Context delegates to strategy interface
- Runtime selection (composition)
- Use when: Different algorithms for same task

```java
class Context {
    private Strategy strategy;
    void execute() {
        strategy.doAlgorithm(); // Entire algorithm varies
    }
}
```

---

## Advantages

### 1. **Code Reuse**
- Common algorithm structure is written once
- Reduces duplication across similar classes

### 2. **Consistent Structure**
- All implementations follow the same algorithm flow
- Easier to understand and maintain

### 3. **Flexibility**
- Easy to add new variations by extending base class
- Hook methods provide optional customization

### 4. **Control**
- Base class controls the algorithm structure
- Subclasses can't accidentally break the flow

### 5. **Open/Closed Principle**
- Open for extension (new subclasses)
- Closed for modification (template method is final)

---

## Disadvantages

### 1. **Inflexible Structure**
- Can't change the algorithm's sequence
- All implementations must follow the same steps

### 2. **Inheritance Required**
- Creates tight coupling between base and subclasses
- Can lead to inheritance hierarchies

### 3. **Difficult to Debug**
- Flow jumps between base class and subclasses
- Can be hard to trace execution

### 4. **Liskov Substitution Principle Violation Risk**
- Subclasses might not be true substitutes if they override incorrectly

---

## Real-World Applications

### 1. **Testing Frameworks**
```java
public abstract class TestCase {
    public final void runTest() {
        setUp();
        runTestCase();
        tearDown();
    }
    protected abstract void runTestCase();
    protected void setUp() {}
    protected void tearDown() {}
}
```

### 2. **Build Processes**
- Compile → Test → Package → Deploy
- Each project type implements compilation differently

### 3. **Data Processing**
- Import → Parse → Validate → Transform → Export
- Different formats (CSV, JSON, XML, Excel)

### 4. **Document Generation**
- Load template → Fill data → Format → Save
- Different output formats (PDF, Word, HTML)

### 5. **Game AI**
- Perceive environment → Think → Act
- Different AI behaviors for different characters

### 6. **Java Collections**
```java
// AbstractList uses Template Method
public abstract class AbstractList<E> {
    public boolean addAll(int index, Collection<? extends E> c) {
        // Template method that uses abstract get(), set(), etc.
    }
    abstract public E get(int index);
}
```

---

## Best Practices

### 1. **Make Template Method Final**
```java
public final void templateMethod() {
    // Prevents subclasses from changing the algorithm
}
```

### 2. **Use Meaningful Method Names**
```java
// Good
protected abstract void parseData();

// Bad
protected abstract void step2();
```

### 3. **Provide Hook Methods for Optional Behavior**
```java
// Hook method with default implementation
protected boolean requiresValidation() {
    return true; // Default behavior
}
```

### 4. **Document the Template Method**
```java
/**
 * Template method defining the data processing algorithm.
 * This method should not be overridden. Subclasses should
 * implement the abstract methods instead.
 */
public final void processData() { ... }
```

### 5. **Keep the Template Method Simple**
- Don't overcomplicate the algorithm
- Each step should have a clear purpose

### 6. **Use Abstract Methods for Required Steps**
```java
protected abstract void readData();  // Must be implemented
```

### 7. **Use Protected Access**
```java
// Allow subclasses to override, but hide from external clients
protected void parseData() { ... }
```

---

## Running the Example

### Run the Template Method demo:
```bash
./gradlew runTemplateMethod
```

### What You'll See:
1. **CSV Processing** - Simple data processing
2. **JSON Processing** - With uppercase transformation
3. **XML Processing** - With ID prefix transformation
4. **Polymorphism** - Switching processors at runtime
5. **Custom Processor** - Demonstrating extensibility

---

## Key Takeaways

1. **Template Method defines algorithm skeleton** in base class
2. **Subclasses implement specific steps** without changing structure
3. **Promotes code reuse** and consistency across implementations
4. **Hook methods** provide optional customization points
5. **Final template method** prevents structure modification
6. **Use for algorithms with fixed structure** but varying implementations
7. **Different from Strategy** - inheritance vs composition

---

## Related Patterns

- **Strategy**: Alternative to Template Method using composition
- **Factory Method**: Often called by Template Methods
- **Builder**: Can use Template Method for the building process
- **Command**: Can be used to implement undo in Template Method steps

---

## Further Reading

- "Design Patterns: Elements of Reusable Object-Oriented Software" (Gang of Four)
- "Head First Design Patterns" by Freeman & Robson
- [Refactoring.Guru - Template Method](https://refactoring.guru/design-patterns/template-method)

---

**Remember:** Template Method is about defining the skeleton of an algorithm and letting subclasses fill in the details. It's inheritance-based and provides a fixed structure with customizable steps!
