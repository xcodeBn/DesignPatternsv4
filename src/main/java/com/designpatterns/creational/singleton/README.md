# Singleton Pattern

## What is it?

The Singleton pattern ensures that **a class has only one instance** and provides a **global point of access** to that instance.

Think of it like this: In a company, there's only ONE CEO. No matter who in the company wants to contact the CEO, they all reach the same person. That's what Singleton does for objects.

## Why do we need it?

### Problem it Solves

Sometimes you need exactly ONE instance of a class:
- **Database Connection Pool** - You don't want 50 different connection managers
- **Configuration Manager** - All parts of your app should use the same config
- **Logger** - All logs should go to the same place
- **Cache Manager** - One cache for the entire application
- **Thread Pool** - One pool to manage all threads

Having multiple instances of these would cause:
- **Wasted memory** - Duplicate objects doing the same thing
- **Inconsistent state** - Different instances might have different data
- **Resource conflicts** - Multiple database connection managers fighting for same resources

## How does it work?

### Key Components

1. **Private Constructor** - Prevents others from creating instances
2. **Private Static Instance** - Holds the single instance
3. **Public Static Method** - Provides global access point (usually called `getInstance()`)

### Implementation Approaches

#### 1. Bill Pugh Singleton (Recommended) ✅

```java
public class DatabaseConnection {
    private DatabaseConnection() { }

    private static class SingletonHelper {
        private static final DatabaseConnection INSTANCE = new DatabaseConnection();
    }

    public static DatabaseConnection getInstance() {
        return SingletonHelper.INSTANCE;
    }
}
```

**Advantages:**
- Thread-safe without synchronization overhead
- Lazy initialization (created only when needed)
- Best performance
- **This is what we use in the example!**

#### 2. Eager Initialization

```java
public class ConfigurationManager {
    private static final ConfigurationManager INSTANCE = new ConfigurationManager();

    private ConfigurationManager() { }

    public static ConfigurationManager getInstance() {
        return INSTANCE;
    }
}
```

**Advantages:**
- Very simple
- Thread-safe by default
- Good when instance is always needed

**Disadvantages:**
- Instance created at class loading, even if never used
- No lazy initialization

#### 3. Thread-Safe Lazy Initialization (Not Recommended)

```java
public class LazySingleton {
    private static LazySingleton instance;

    private LazySingleton() { }

    public static synchronized LazySingleton getInstance() {
        if (instance == null) {
            instance = new LazySingleton();
        }
        return instance;
    }
}
```

**Disadvantages:**
- Synchronization overhead on every call
- Performance penalty
- Better alternatives exist (use Bill Pugh instead)

## Real-World Examples

### In This Repository

We demonstrate TWO realistic use cases:

#### 1. Database Connection Manager
```java
DatabaseConnection db = DatabaseConnection.getInstance();
db.executeQuery("SELECT * FROM users");
```

**Why Singleton?**
- Database connections are expensive to create
- Need consistent connection configuration
- Prevent resource exhaustion

#### 2. Application Configuration Manager
```java
ConfigurationManager config = ConfigurationManager.getInstance();
String appName = config.getConfig("app.name");
```

**Why Singleton?**
- All parts of app need same configuration
- Changes should be visible everywhere
- Avoid duplicate config loading

### In Popular Frameworks

- **Java:** `Runtime.getRuntime()` is a Singleton
- **Spring Framework:** Beans are Singletons by default
- **Android:** System services are Singletons
- **Logging Libraries:** Loggers are typically Singletons

## When to Use

### Use Singleton When:
✅ You need exactly one instance of a class
✅ Instance should be accessible globally
✅ Lazy initialization is beneficial
✅ Resource is expensive to create (DB connections, thread pools)

### DON'T Use Singleton When:
❌ You might need multiple instances later
❌ It makes testing difficult (consider Dependency Injection instead)
❌ It introduces global state (can make code harder to reason about)
❌ You're just trying to avoid passing parameters

## Common Pitfalls

### 1. Breaking Singleton with Reflection

```java
// DON'T DO THIS! This breaks the singleton
Constructor<DatabaseConnection> constructor =
    DatabaseConnection.class.getDeclaredConstructor();
constructor.setAccessible(true);
DatabaseConnection instance = constructor.newInstance();
```

**Solution:** Throw exception in constructor if instance already exists.

### 2. Breaking Singleton with Serialization

If your Singleton implements `Serializable`, deserialization creates new instances.

**Solution:** Implement `readResolve()` method:
```java
protected Object readResolve() {
    return getInstance();
}
```

### 3. Breaking Singleton with Cloning

**Solution:** Override `clone()` to throw exception:
```java
@Override
protected Object clone() throws CloneNotSupportedException {
    throw new CloneNotSupportedException("Cannot clone singleton");
}
```

### 4. Threading Issues

Always ensure your Singleton is thread-safe. Use Bill Pugh or eager initialization.

## Testing Considerations

Singletons can make testing harder because:
- Global state persists between tests
- Difficult to mock or stub
- Can create hidden dependencies

**Modern Alternative:** Consider using **Dependency Injection** frameworks like Spring, which give you singleton-like behavior but more testability.

## UML Diagram

```
┌─────────────────────────┐
│   DatabaseConnection    │
├─────────────────────────┤
│ - instance: static      │
├─────────────────────────┤
│ - DatabaseConnection()  │  (private constructor)
│ + getInstance(): static │  (global access point)
│ + executeQuery()        │
└─────────────────────────┘
```

## Key Takeaways

1. **One Instance, One Purpose** - Singleton ensures exactly one instance exists
2. **Global Access** - Accessible from anywhere in the application
3. **Lazy or Eager** - Can be created on demand or at startup
4. **Thread Safety Matters** - Use Bill Pugh or eager initialization
5. **Use Wisely** - Don't overuse; consider alternatives like Dependency Injection

## Running the Example

```bash
# Run the Singleton pattern demonstration
./gradlew runSingleton
```

This will show you:
- How singleton maintains single instance
- Database connection management
- Configuration management
- Proof that all references point to same instance

## Related Patterns

- **Factory Method** - Can return Singleton instances
- **Abstract Factory** - Factories themselves are often Singletons
- **Builder** - Builder instances are often Singletons

## Further Reading

- [Effective Java by Joshua Bloch - Item 3: Enforce the singleton property](https://www.oreilly.com/library/view/effective-java/9780134686097/)
- [Gang of Four Design Patterns](https://en.wikipedia.org/wiki/Design_Patterns)

---

**Author:** Hassan Bazzoun
**Pattern Category:** Creational
**Difficulty Level:** Beginner ⭐
