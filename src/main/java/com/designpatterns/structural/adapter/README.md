# Adapter Pattern

## What is it?

The Adapter pattern allows **incompatible interfaces to work together**. It acts as a bridge between two incompatible interfaces by wrapping an existing class with a new interface.

Think of it like this: You buy a new laptop with USB-C ports, but your mouse has a regular USB-A connector. Instead of buying a new mouse or laptop, you use a **USB adapter** to make them compatible. That's exactly what the Adapter pattern does in software!

## Why do we need it?

### Problem it Solves

You often encounter situations where:
- **Legacy code** uses one interface, but new code uses another
- **Third-party libraries** have different interfaces than your application expects
- **Reusable components** don't match your current system's interface
- You want to use a class but its interface isn't compatible

Without the Adapter pattern, you'd have to:
- ❌ Modify existing code (risky, violates Open-Closed Principle)
- ❌ Duplicate functionality in new classes (code duplication)
- ❌ Force classes to implement specific interfaces (may not be possible)

### Real-World Problems Adapter Solves

1. **Media Players** - Supporting multiple formats (MP3, MP4, VLC) with one interface
2. **Database Adapters** - Making different databases work with one API
3. **Payment Gateways** - Integrating multiple payment providers with consistent interface
4. **File Readers** - Converting different file formats to a common format
5. **API Wrappers** - Making third-party APIs match your application's interface

## How does it work?

### Key Components

1. **Target Interface** (`MediaPlayer`) - The interface that the client expects
2. **Adaptee** (`AdvancedMediaPlayer`) - The existing interface that needs adapting
3. **Adapter** (`MediaAdapter`) - Converts Adaptee interface to Target interface
4. **Client** (`AudioPlayer`) - Works with Target interface, unaware of adaptation

### The Flow

```
Client → Target Interface → Adapter → Adaptee Interface → Concrete Adaptee
                              ↑
                         (Translation happens here)
```

## Implementation Example

### Our Scenario: Universal Audio Player

We have an audio player that originally only played MP3 files. Now we want to support VLC and MP4 formats, but these use a different interface.

#### 1. Target Interface (What Client Expects)

```java
public interface MediaPlayer {
    void play(String audioType, String fileName);
}
```

#### 2. Adaptee Interface (Incompatible Interface)

```java
public interface AdvancedMediaPlayer {
    void playVlc(String fileName);
    void playMp4(String fileName);
}
```

**The Problem:** Client expects `play()`, but advanced players have `playVlc()` and `playMp4()`.

#### 3. Concrete Adaptees

```java
public class VlcPlayer implements AdvancedMediaPlayer {
    public void playVlc(String fileName) {
        System.out.println("Playing VLC file: " + fileName);
    }

    public void playMp4(String fileName) {
        // VLC player doesn't play MP4
    }
}

public class Mp4Player implements AdvancedMediaPlayer {
    public void playVlc(String fileName) {
        // MP4 player doesn't play VLC
    }

    public void playMp4(String fileName) {
        System.out.println("Playing MP4 file: " + fileName);
    }
}
```

#### 4. The Adapter (Makes Them Compatible!)

```java
public class MediaAdapter implements MediaPlayer {
    private AdvancedMediaPlayer advancedMediaPlayer;

    public MediaAdapter(String audioType) {
        if (audioType.equalsIgnoreCase("vlc")) {
            advancedMediaPlayer = new VlcPlayer();
        } else if (audioType.equalsIgnoreCase("mp4")) {
            advancedMediaPlayer = new Mp4Player();
        }
    }

    @Override
    public void play(String audioType, String fileName) {
        if (audioType.equalsIgnoreCase("vlc")) {
            advancedMediaPlayer.playVlc(fileName);  // Adapt!
        } else if (audioType.equalsIgnoreCase("mp4")) {
            advancedMediaPlayer.playMp4(fileName);  // Adapt!
        }
    }
}
```

**The Magic:** Adapter implements `MediaPlayer` (what client expects) but internally uses `AdvancedMediaPlayer` (what we're adapting).

#### 5. Client Code (No Changes Needed!)

```java
public class AudioPlayer implements MediaPlayer {
    private MediaAdapter mediaAdapter;

    @Override
    public void play(String audioType, String fileName) {
        // Native support for MP3
        if (audioType.equalsIgnoreCase("mp3")) {
            System.out.println("Playing MP3: " + fileName);
        }
        // Use adapter for VLC and MP4
        else if (audioType.equalsIgnoreCase("vlc") ||
                 audioType.equalsIgnoreCase("mp4")) {
            mediaAdapter = new MediaAdapter(audioType);
            mediaAdapter.play(audioType, fileName);
        }
    }
}
```

## Real-World Examples

### In This Repository

We demonstrate a **Universal Audio Player** that:
- Natively plays MP3 files
- Uses adapter to play VLC files (through VlcPlayer)
- Uses adapter to play MP4 files (through Mp4Player)
- Handles playlists with mixed formats
- All through the same `MediaPlayer` interface!

### In Java Standard Library

1. **InputStreamReader** - Adapts InputStream (byte stream) to Reader (character stream)
   ```java
   Reader reader = new InputStreamReader(inputStream);
   ```

2. **Arrays.asList()** - Adapts array to List interface
   ```java
   List<String> list = Arrays.asList(array);
   ```

3. **Collections.enumeration()** - Adapts Iterator to Enumeration
   ```java
   Enumeration<E> e = Collections.enumeration(collection);
   ```

### In Popular Frameworks

- **Spring Framework** - Database adapters (JDBC, Hibernate, JPA)
- **Android** - RecyclerView.Adapter adapts data to views
- **SLF4J** - Logging facade that adapts various logging frameworks
- **JDBC** - Database drivers adapt to common JDBC interface

## Types of Adapters

### 1. Object Adapter (Used in our example) ✅

Uses composition - adapter contains an instance of the adaptee.

```java
public class MediaAdapter implements MediaPlayer {
    private AdvancedMediaPlayer advancedMediaPlayer;  // Composition

    public MediaAdapter(String audioType) {
        this.advancedMediaPlayer = createPlayer(audioType);
    }
}
```

**Advantages:**
- More flexible
- Can adapt multiple adaptees
- Preferred approach in Java (composition over inheritance)

### 2. Class Adapter

Uses inheritance - adapter extends the adaptee.

```java
public class MediaAdapter extends VlcPlayer implements MediaPlayer {
    // Uses inheritance
}
```

**Disadvantages:**
- Less flexible (single inheritance in Java)
- Tightly coupled to specific adaptee
- Not used in our example

## When to Use

### Use Adapter Pattern When:

✅ **Working with legacy code** that you can't modify
✅ **Integrating third-party libraries** with incompatible interfaces
✅ **Reusing existing classes** that don't match your interface
✅ **Creating a unified interface** for multiple implementations
✅ **Supporting multiple data sources/formats** with consistent API

### DON'T Use Adapter When:

❌ You can modify the original class to match your interface
❌ The interfaces are already compatible
❌ You're just trying to avoid passing parameters
❌ The adaptation logic is trivial (may be overkill)

## Benefits

1. **Single Responsibility Principle** - Separation of interface conversion from business logic
2. **Open-Closed Principle** - Add new adapters without modifying existing code
3. **Reusability** - Existing classes can be reused with different interfaces
4. **Flexibility** - Easy to swap implementations
5. **Compatibility** - Makes incompatible interfaces work together

## Common Pitfalls

### 1. Over-Adapting

Don't create adapters for simple type conversions:
```java
// ❌ Overkill - just use a simple method
class StringToIntAdapter {
    int convert(String s) { return Integer.parseInt(s); }
}

// ✅ Better - direct conversion
int value = Integer.parseInt(string);
```

### 2. Complex Adaptation Logic

If the adapter becomes too complex, reconsider the design:
```java
// ❌ Adapter doing too much
class ComplexAdapter implements TargetInterface {
    // 500 lines of complex transformation logic
}

// ✅ Consider redesigning the interfaces or using Strategy pattern
```

### 3. Performance Overhead

Each adapter call adds a layer of indirection:
```java
Client → Adapter → Adaptee
```
Be mindful in performance-critical code.

### 4. Confusing with Decorator

**Adapter** changes the interface (makes incompatible interfaces compatible)
**Decorator** keeps the same interface (adds functionality)

## UML Diagram

```
┌─────────────┐
│   Client    │
│(AudioPlayer)│
└─────┬───────┘
      │ uses
      ↓
┌─────────────────────┐
│  <<interface>>      │
│   MediaPlayer       │
├─────────────────────┤
│ + play()            │
└───────▲─────────────┘
        │ implements
        │
    ┌───┴──────────────┐
    │                  │
┌───┴────────┐  ┌──────┴────────┐
│AudioPlayer │  │ MediaAdapter  │──────┐ contains
└────────────┘  └───────────────┘      │
                                       ↓
                        ┌───────────────────────────┐
                        │     <<interface>>         │
                        │  AdvancedMediaPlayer      │
                        ├───────────────────────────┤
                        │ + playVlc()               │
                        │ + playMp4()               │
                        └────────▲──────────────────┘
                                 │ implements
                        ┌────────┴─────────┐
                        │                  │
                 ┌──────┴─────┐     ┌─────┴──────┐
                 │  VlcPlayer │     │  Mp4Player │
                 └────────────┘     └────────────┘
```

## Testing Considerations

Adapter pattern makes testing easier:

```java
// Can test adapter in isolation
@Test
public void testMediaAdapter() {
    MediaAdapter adapter = new MediaAdapter("mp4");
    adapter.play("mp4", "test.mp4");
    // Verify behavior
}

// Can mock the adaptee
@Test
public void testWithMockAdaptee() {
    AdvancedMediaPlayer mockPlayer = mock(AdvancedMediaPlayer.class);
    // Test adapter with mock
}
```

## Comparison with Other Patterns

| Pattern | Purpose | Interface Change |
|---------|---------|------------------|
| **Adapter** | Make incompatible interfaces compatible | Changes interface |
| **Decorator** | Add behavior without changing interface | Same interface |
| **Proxy** | Control access to object | Same interface |
| **Facade** | Simplify complex subsystem | New simplified interface |
| **Bridge** | Separate abstraction from implementation | Different hierarchy |

## Best Practices

1. ✅ **Use Object Adapter** (composition) over Class Adapter (inheritance)
2. ✅ **Keep adapters simple** - only interface conversion, no business logic
3. ✅ **One adapter per adaptee** - don't create god adapters
4. ✅ **Document what's being adapted** - clear comments about the adaptation
5. ✅ **Consider bidirectional adapters** - if you need to convert both ways

## Real-World Use Case: Payment Gateway Integration

```java
// Target interface your application uses
public interface PaymentProcessor {
    void processPayment(double amount);
}

// Adaptee 1: PayPal's API (incompatible)
public class PayPalAPI {
    public void sendPayment(PayPalAccount account, Money money) {
        // PayPal-specific logic
    }
}

// Adaptee 2: Stripe's API (incompatible)
public class StripeAPI {
    public void charge(StripeToken token, long amountInCents) {
        // Stripe-specific logic
    }
}

// Adapter for PayPal
public class PayPalAdapter implements PaymentProcessor {
    private PayPalAPI paypalAPI;

    @Override
    public void processPayment(double amount) {
        // Adapt generic call to PayPal-specific call
        paypalAPI.sendPayment(account, convertToMoney(amount));
    }
}

// Adapter for Stripe
public class StripeAdapter implements PaymentProcessor {
    private StripeAPI stripeAPI;

    @Override
    public void processPayment(double amount) {
        // Adapt generic call to Stripe-specific call
        stripeAPI.charge(token, convertToCents(amount));
    }
}

// Client code - works with any payment gateway!
public class CheckoutService {
    private PaymentProcessor processor;

    public void checkout(double total) {
        processor.processPayment(total);  // Same interface!
    }
}
```

## Key Takeaways

1. **Bridge for Incompatibility** - Adapter makes incompatible interfaces work together
2. **No Client Changes** - Client code doesn't need to change when adapting
3. **Composition Over Inheritance** - Use object adapter (composition) in Java
4. **Real-World Everywhere** - Very common pattern in real applications
5. **SOLID Principles** - Follows Open-Closed and Single Responsibility
6. **Legacy Integration** - Perfect for integrating legacy or third-party code

## Running the Example

```bash
# Compile the Adapter pattern
./gradlew build

# Run the demonstration
./gradlew runAdapter

# Or run directly with Java
java com.designpatterns.structural.adapter.AdapterDemo
```

This will show you:
- Playing different audio formats through same interface
- Mixed-format playlist demonstration
- Benefits of adapter pattern
- Error handling for unsupported formats

## Related Patterns

- **Bridge** - Similar structure but different intent (separates abstraction from implementation)
- **Decorator** - Also wraps objects, but adds functionality instead of changing interface
- **Proxy** - Similar structure but controls access instead of adapting interface
- **Facade** - Simplifies interface instead of adapting to existing one

## Further Reading

- [Gang of Four Design Patterns](https://en.wikipedia.org/wiki/Design_Patterns)
- [Head First Design Patterns - Adapter Chapter](https://www.oreilly.com/library/view/head-first-design/0596007124/)
- [Effective Java by Joshua Bloch - Item 65: Prefer interfaces to reflection](https://www.oreilly.com/library/view/effective-java/9780134686097/)

---

**Author:** Hassan Bazzoun
**Pattern Category:** Structural
**Difficulty Level:** Beginner ⭐⭐
**Use Case Frequency:** Very High 🔥🔥🔥
