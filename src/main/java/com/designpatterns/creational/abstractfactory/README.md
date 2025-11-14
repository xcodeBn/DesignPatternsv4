# Abstract Factory Pattern

## What is it?

The Abstract Factory pattern provides an **interface for creating families of related or dependent objects** without specifying their concrete classes. It's like a "factory of factories."

Think of it like a furniture store: A modern furniture factory creates modern chairs, modern tables, and modern sofas. A Victorian furniture factory creates Victorian chairs, Victorian tables, and Victorian sofas. You pick a factory style, and all furniture matches.

## Why do we need it?

### The Problem

You're building a cross-platform UI application:

```java
// ❌ Without Abstract Factory - Mixing incompatible UI styles!
Button button;
Checkbox checkbox;

if (isWindows()) {
    button = new WindowsButton();
    // Oops! Forgot to check OS here
    checkbox = new MacCheckbox();  // INCONSISTENT!
}
```

**Problems:**
1. **Inconsistent families** - Easy to mix Windows and Mac components
2. **Scattered logic** - Platform checks everywhere
3. **Hard to maintain** - Adding new platform requires changes everywhere
4. **Violates Open/Closed** - Can't add new families without modifying code

### The Solution

```java
// ✅ With Abstract Factory
UIFactory factory = getFactory(); // Windows or Mac factory
Button button = factory.createButton();
Checkbox checkbox = factory.createCheckbox();
// Guaranteed to be consistent!
```

**Benefits:**
- **Consistency** - All components from same family
- **Isolation** - Platform-specific code in factories
- **Easy to extend** - Add new families by creating new factory
- **Single Responsibility** - Each factory creates one family

## How does it work?

### Key Components

1. **Abstract Factory** (`UIFactory`) - Interface for creating products
2. **Concrete Factories** (`WindowsFactory`, `MacFactory`) - Implement creation methods
3. **Abstract Products** (`Button`, `Checkbox`) - Interfaces for product types
4. **Concrete Products** (`WindowsButton`, `MacButton`, etc.) - Specific implementations
5. **Client** (`Application`) - Uses factory to create products

### Structure

```
Client
  ↓ uses
AbstractFactory          AbstractProduct
  ↑ implements              ↑ implements
  |                         |
  ├─ ConcreteFactory1 ────→ ConcreteProduct1
  └─ ConcreteFactory2 ────→ ConcreteProduct2
```

## Real-World Examples

### In This Repository

**Cross-Platform UI System:**
```java
// Windows style
UIFactory windowsFactory = new WindowsFactory();
Button btn = windowsFactory.createButton();  // Windows button
Checkbox chk = windowsFactory.createCheckbox(); // Windows checkbox

// Mac style
UIFactory macFactory = new MacFactory();
Button btn2 = macFactory.createButton();  // Mac button
Checkbox chk2 = macFactory.createCheckbox(); // Mac checkbox
```

### In Real Applications

**GUI Frameworks:**
- **Java Swing/AWT** - Different look-and-feel factories (Metal, Windows, Mac)
- **Qt** - Platform-specific widget factories

**Database Access:**
```java
// Abstract Factory for different databases
DatabaseFactory factory = DatabaseFactory.getFactory("MySQL");
Connection conn = factory.createConnection();
Statement stmt = factory.createStatement();
```

**Game Development:**
```java
// Different enemy families for different levels
EnemyFactory forestFactory = new ForestEnemyFactory();
Enemy goblin = forestFactory.createMelee();  // Forest goblin
Enemy archer = forestFactory.createRanged(); // Forest archer

EnemyFactory desertFactory = new DesertEnemyFactory();
Enemy scorpion = desertFactory.createMelee();  // Desert scorpion
Enemy sniper = desertFactory.createRanged();   // Desert sniper
```

**Document Generators:**
```java
DocumentFactory pdfFactory = new PDFFactory();
Document doc = pdfFactory.createDocument();
Image img = pdfFactory.createImage();
// All PDF-compatible

DocumentFactory htmlFactory = new HTMLFactory();
Document doc2 = htmlFactory.createDocument();
Image img2 = htmlFactory.createImage();
// All HTML-compatible
```

## When to Use

### Use Abstract Factory When:
✅ **System must be independent** of how products are created
✅ **Need families of related products** that must be used together
✅ **Want to ensure consistency** among products
✅ **Multiple platforms/themes** need different implementations
✅ Examples: UI toolkits, cross-platform apps, theme systems

### DON'T Use Abstract Factory When:
❌ Only **one product family** exists
❌ Products **aren't related** or don't need to be consistent
❌ Simple **Factory Method** would suffice
❌ Adds **unnecessary complexity** for simple cases

## Difference from Factory Method

| Aspect | Factory Method | Abstract Factory |
|--------|----------------|------------------|
| **Purpose** | Create ONE product | Create FAMILIES of products |
| **Complexity** | Simpler | More complex |
| **Example** | `PaymentFactory.createPayment()` | `UIFactory.createButton(), createCheckbox()` |
| **Use When** | Need to create single type | Need consistent families |

## Advantages

1. **Consistency** - Products from same factory guaranteed compatible
2. **Isolation** - Concrete classes isolated in factories
3. **Easy to extend** - Add new families by adding new factory
4. **Single Responsibility** - Each factory creates one family
5. **Open/Closed Principle** - Open for extension, closed for modification

## Disadvantages

1. **Complexity** - More classes and interfaces
2. **Rigid** - Adding new product type requires changing all factories
3. **Overhead** - Might be overkill for simple cases

## Best Practices

### 1. Use Enum or Configuration for Factory Selection

```java
public class FactoryProducer {
    public static UIFactory getFactory(OS os) {
        switch(os) {
            case WINDOWS: return new WindowsFactory();
            case MAC: return new MacFactory();
            case LINUX: return new LinuxFactory();
            default: throw new IllegalArgumentException();
        }
    }
}
```

### 2. Return Interfaces, Not Concrete Classes

```java
// ✅ Good
public interface UIFactory {
    Button createButton();  // Returns interface
    Checkbox createCheckbox();
}

// ❌ Bad
public interface UIFactory {
    WindowsButton createButton();  // Returns concrete class!
}
```

### 3. Consider Default Implementations

```java
public interface UIFactory {
    Button createButton();
    Checkbox createCheckbox();

    // Default method for optional products
    default Scrollbar createScrollbar() {
        return new DefaultScrollbar();
    }
}
```

### 4. Use Abstract Factory with Dependency Injection

```java
@Configuration
public class AppConfig {
    @Bean
    public UIFactory uiFactory() {
        if (System.getProperty("os.name").contains("Win")) {
            return new WindowsFactory();
        }
        return new MacFactory();
    }

    @Bean
    public Application application(UIFactory factory) {
        return new Application(factory);
    }
}
```

## Testing

```java
@Test
public void testWindowsFactory() {
    UIFactory factory = new WindowsFactory();

    Button button = factory.createButton();
    Checkbox checkbox = factory.createCheckbox();

    assertTrue(button instanceof WindowsButton);
    assertTrue(checkbox instanceof WindowsCheckbox);
}

@Test
public void testProductConsistency() {
    UIFactory factory = new MacFactory();

    Button button = factory.createButton();
    Checkbox checkbox = factory.createCheckbox();

    // Both should be Mac components
    assertTrue(button instanceof MacButton);
    assertTrue(checkbox instanceof MacCheckbox);
}
```

## Common Interview Questions

**Q: What's the difference between Abstract Factory and Factory Method?**
A: Factory Method creates ONE product type; Abstract Factory creates FAMILIES of related products.

**Q: When would you use Abstract Factory?**
A: When you need to create families of related objects that must be consistent (e.g., UI themes, database drivers for different databases).

**Q: What are the drawbacks?**
A: More complex, requires more classes, and adding new product types requires changing all factories.

**Q: Can you give a real-world example?**
A: Java's AWT/Swing with different Look-and-Feel (Metal, Windows, Mac) is a classic example.

## Running the Example

```bash
# Run the Abstract Factory pattern demonstration
./gradlew runAbstractFactory
```

This will show you:
- Creating Windows-themed UI
- Creating Mac-themed UI
- Runtime factory selection based on OS
- Ensuring UI consistency

## Related Patterns

- **Factory Method** - Simpler version for single products
- **Singleton** - Factories are often Singletons
- **Prototype** - Factories can use prototypes to create products
- **Builder** - Alternative for creating complex objects

## Key Takeaways

1. **Families, Not Singles** - Use for creating related product families
2. **Consistency Guaranteed** - All products from same family match
3. **Platform Independence** - Client doesn't know concrete classes
4. **Easy to Extend** - Add new families by adding new factory
5. **Real-World Use** - UI toolkits, database access, theme systems
6. **Trade-off** - More complexity for guaranteed consistency

---

**Author:** Hassan Bazzoun
**Pattern Category:** Creational
**Difficulty Level:** Advanced ⭐⭐⭐
