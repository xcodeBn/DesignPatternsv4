# Proxy Design Pattern

## Overview
The Proxy pattern provides a surrogate or placeholder for another object to control access to it. It acts as an intermediary between the client and the real object, adding an extra level of indirection to support controlled, intelligent, or secure access.

**Author:** Hassan Bazzoun

## Intent
- Provide a placeholder for another object to control access to it
- Add lazy initialization, access control, logging, caching, or other functionality
- Create expensive objects on demand (lazy loading)
- Control access to the original object

## Pattern Type
**Structural Pattern** - Concerns class and object composition to form larger structures.

## UML Diagram
```
    <<interface>>
       Image
         |
         | implements
         |
    +----+----+
    |         |
RealImage  ProxyImage
             |
             | has-a (lazy)
             |
          RealImage
```

## Components

### 1. Subject Interface (`Image.java`)
- Defines the common interface for RealSubject and Proxy
- Ensures proxy can be used wherever the real object is expected
- Methods: `display()`, `getImageInfo()`

### 2. Real Subject (`RealImage.java`)
- The actual object that the proxy represents
- Contains the real business logic
- Expensive to create (simulates 2-second load time)
- Performs the actual work when requested

### 3. Proxy (`ProxyImage.java`)
- Maintains a reference to the RealSubject
- Controls access to the RealSubject
- Implements lazy loading (creates RealImage only when needed)
- Provides caching (reuses the loaded instance)
- Adds access control (tracks usage count)
- Delegates requests to RealSubject when appropriate

## Implementation Details

### Lazy Loading
```java
@Override
public void display() {
    if (realImage == null) {
        // Create expensive object only when needed
        realImage = new RealImage(filename);
    }
    realImage.display();
}
```

### Benefits Demonstrated
1. **Lazy Initialization**: RealImage created only when `display()` is first called
2. **Caching**: Once loaded, the same RealImage instance is reused
3. **Access Control**: Proxy tracks access count and can enforce rules
4. **Performance**: Can query metadata without loading the actual image
5. **Memory Efficiency**: Unused images are never loaded into memory

## Types of Proxies

### 1. Virtual Proxy (Implemented Here)
- Controls access to expensive-to-create objects
- Creates the object lazily on first use
- **Use case**: Loading large images, videos, or documents

### 2. Protection Proxy
- Controls access based on permissions
- Checks authentication/authorization before delegating
- **Use case**: Securing sensitive operations or data

### 3. Remote Proxy
- Represents an object in a different address space
- Handles communication with remote objects
- **Use case**: RMI, web services, distributed systems

### 4. Smart Proxy
- Adds additional functionality when accessing an object
- Examples: reference counting, locking, logging
- **Use case**: Resource management, debugging

### 5. Cache Proxy
- Stores results of expensive operations
- Returns cached results for repeated requests
- **Use case**: Database queries, API calls

### 6. Firewall Proxy
- Controls network access to objects
- Protects subjects from bad clients
- **Use case**: Network security

## When to Use

### Use Proxy Pattern When:
- ✅ You need lazy initialization of expensive objects
- ✅ You want to control access to an object
- ✅ You need to add functionality without changing the original object
- ✅ You want to cache expensive operations
- ✅ You need to track object usage or access
- ✅ You're working with remote objects or services
- ✅ You need to add security or validation before accessing an object

### Don't Use When:
- ❌ The overhead of the proxy outweighs its benefits
- ❌ Direct access is simpler and sufficient
- ❌ The real object is already lightweight
- ❌ You don't need lazy loading or access control

## Real-World Examples

### 1. Image Loading (Our Example)
- Proxy delays loading large images until needed
- Caches loaded images for reuse
- Tracks image access statistics

### 2. Virtual Proxy in Web Browsers
- Images on web pages use placeholders
- Actual image data loaded only when scrolled into view
- Improves page load time

### 3. Hibernate ORM
- Uses proxies for lazy loading of database entities
- Related objects loaded only when accessed
- Reduces database queries

### 4. Spring Framework
- `@Lazy` annotation creates proxy beans
- Bean created only when first accessed
- Improves application startup time

### 5. Java RMI (Remote Method Invocation)
- Stub acts as proxy for remote objects
- Handles network communication transparently
- Client code doesn't know object is remote

### 6. Security Proxies
- ATM card acts as proxy for bank account
- Validates PIN before allowing access
- Controls withdrawal limits

### 7. Content Delivery Networks (CDN)
- CDN acts as proxy for origin server
- Caches content closer to users
- Reduces latency and server load

## Advantages
1. ✅ **Lazy Initialization**: Expensive objects created only when needed
2. ✅ **Performance**: Saves time and memory for unused objects
3. ✅ **Access Control**: Centralized control over object access
4. ✅ **Security**: Can add authentication/authorization
5. ✅ **Caching**: Reuse expensive computations or loaded data
6. ✅ **Transparency**: Client code doesn't need to know it's using a proxy
7. ✅ **Open/Closed Principle**: Add functionality without modifying original object
8. ✅ **Logging/Monitoring**: Track usage and performance
9. ✅ **Remote Access**: Simplifies working with remote objects

## Disadvantages
1. ❌ **Complexity**: Adds another layer of indirection
2. ❌ **Response Time**: May introduce slight delays for first access
3. ❌ **Memory Overhead**: Proxy itself consumes memory
4. ❌ **Debugging**: Can make debugging more difficult
5. ❌ **Maintenance**: More classes to maintain

## Design Principles Applied
- **Single Responsibility**: Proxy handles access control, RealSubject handles business logic
- **Open/Closed**: Can add new proxy types without modifying existing code
- **Liskov Substitution**: Proxy can be used wherever RealSubject is expected
- **Interface Segregation**: Simple, focused interface
- **Dependency Inversion**: Both depend on Image interface abstraction

## Relationship with Other Patterns

### Similar Patterns
- **Decorator**: Similar structure but different intent
  - Decorator adds responsibilities, Proxy controls access
  - Decorator can stack multiple wrappers, Proxy typically single
  - Decorator managed by client, Proxy manages the real object

- **Adapter**: Changes interface, Proxy keeps same interface
- **Facade**: Simplifies complex system, Proxy controls access to single object

### Complementary Patterns
- **Singleton**: Proxy can ensure only one instance of expensive object
- **Factory**: Can use factory to create appropriate proxy type
- **Strategy**: Proxy can change behavior based on strategy

## Running the Demo

### Compile
```bash
# From project root
./gradlew build

# Or compile manually
javac src/main/java/com/designpatterns/structural/proxy/*.java
```

### Run
```bash
# Using Gradle
./gradlew run --args="com.designpatterns.structural.proxy.ProxyDemo"

# Or run directly
java -cp build/classes/java/main com.designpatterns.structural.proxy.ProxyDemo
```

### Expected Output
The demo shows:
1. **Lazy Loading**: Proxies created instantly, images loaded only when needed
2. **Caching**: First display loads image, subsequent displays reuse it
3. **Access Control**: Proxy tracks access count and provides statistics
4. **Performance Comparison**: Shows time/memory savings vs direct instantiation

## Code Example

### Basic Usage
```java
// Create proxy (instant, no loading)
Image image = new ProxyImage("photo.jpg");

// Image loaded only on first display
image.display(); // Loads from disk (slow)

// Subsequent displays use cached instance
image.display(); // Uses cache (fast)
image.display(); // Uses cache (fast)
```

### With Access Control
```java
ProxyImage image = new ProxyImage("document.pdf");

// Get info without loading
System.out.println(image.getImageInfo()); // No loading

// Track usage
image.display();
System.out.println("Accessed " + image.getAccessCount() + " times");
```

## Key Takeaways
1. Proxy provides a placeholder that controls access to the real object
2. Essential for lazy loading expensive resources
3. Enables access control, caching, and monitoring without changing the original object
4. Transparent to the client - same interface as real object
5. Improves performance and resource utilization
6. Foundation for many framework features (ORMs, dependency injection, AOP)

## Further Reading
- "Design Patterns: Elements of Reusable Object-Oriented Software" by Gang of Four
- "Head First Design Patterns" by Freeman & Freeman
- Java Dynamic Proxies (`java.lang.reflect.Proxy`)
- Spring AOP Proxies
- Hibernate Lazy Loading

## Related Patterns
- Adapter Pattern
- Decorator Pattern
- Facade Pattern
- Flyweight Pattern (for sharing proxies)

---
**Pattern Category**: Structural
**Complexity**: ⭐⭐ (Medium)
**Popularity**: ⭐⭐⭐⭐ (Very High)
**Use Cases**: Image loading, ORM lazy loading, security, remote objects, caching
