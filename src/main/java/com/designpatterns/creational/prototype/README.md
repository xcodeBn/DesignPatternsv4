# Prototype Pattern

## What is it?

The Prototype pattern is used to **create new objects by cloning existing objects** (prototypes) rather than creating them from scratch. It's a creational pattern that avoids expensive object creation by copying an existing object.

Think of it like photocopying a document: Instead of writing the same document over and over, you write it once and make copies. Each copy can then be customized as needed.

## Why do we need it?

### The Problem

**Scenario:** You're building a game with thousands of enemy characters.

```java
// ❌ Creating each enemy from scratch - SLOW!
for (int i = 0; i < 1000; i++) {
    Enemy enemy = new Enemy();
    enemy.loadTextures();      // Expensive - reads from disk
    enemy.loadAnimations();     // Expensive - loads 3D models
    enemy.initializeAI();       // Expensive - complex setup
    enemy.loadSoundEffects();   // Expensive - loads audio files
    // ...customize position
}
```

**Problems:**
1. **Slow** - Expensive initialization repeated 1000 times
2. **Resource waste** - Loading same resources repeatedly
3. **Inefficient** - All enemies are identical except position

### The Solution: Prototype Pattern

```java
// ✅ Create one prototype, clone the rest - FAST!
Enemy prototype = new Enemy();
prototype.loadTextures();      // Do expensive initialization ONCE
prototype.loadAnimations();
prototype.initializeAI();

for (int i = 0; i < 1000; i++) {
    Enemy enemy = prototype.clone();  // Fast! Just copy memory
    enemy.setPosition(i * 10, i * 5); // Customize
}
```

**Benefits:**
- **Fast** - Cloning is much faster than initialization
- **Efficient** - Resources loaded once, shared or copied
- **Simple** - Less code, easier to understand

## How does it work?

### Key Concepts

1. **Prototype** - The object to be cloned
2. **Clone** - Create a copy of the prototype
3. **Shallow Copy** - Copy object but share references to internal objects
4. **Deep Copy** - Copy object AND all internal objects

### Implementation in Java

```java
// 1. Implement Cloneable interface
public class Shape implements Cloneable {
    private String color;

    // 2. Override clone() method
    @Override
    public Shape clone() {
        try {
            return (Shape) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }
}

// 3. Use it!
Shape original = new Circle();
original.setColor("Red");

Shape copy = original.clone();  // Fast copy!
copy.setColor("Blue");          // Customize
```

### Shallow vs Deep Copy

**Shallow Copy** (Default):
```java
class Document implements Cloneable {
    private String title;
    private List<String> tags;  // Reference type!

    public Document clone() {
        return (Document) super.clone();  // Shallow copy
    }
}

Document original = new Document("Title");
original.addTag("java");

Document copy = original.clone();
copy.addTag("tutorial");  // ⚠️ MODIFIES ORIGINAL TOO!
// Both share the same List!
```

**Deep Copy** (Correct):
```java
public Document clone() {
    Document cloned = (Document) super.clone();
    cloned.tags = new ArrayList<>(this.tags);  // Copy the list!
    return cloned;
}

// Now they're independent ✓
```

## Real-World Examples

### In This Repository

**1. Shape Cloning System**
```java
// Load prototypes
ShapeCache.loadCache();

// Clone shapes when needed
Shape circle = ShapeCache.getShape("1");
Shape square = ShapeCache.getShape("2");
```

**2. Game Development**
```java
// Create one enemy with expensive initialization
Enemy enemyPrototype = new Enemy();
enemyPrototype.loadAllResources();

// Clone thousands instantly
for (int i = 0; i < 10000; i++) {
    Enemy enemy = enemyPrototype.clone();
    enemy.setPosition(random.nextInt(100), random.nextInt(100));
}
```

**3. Document Templates**
```java
// Create a document template
Document template = new Document("Report Template", "...");
template.addStyles();

// Clone for each user
Document userDoc = template.deepCopy();
userDoc.setTitle("John's Report");
```

### In Real Applications

**Java Standard Library**
```java
ArrayList<String> original = new ArrayList<>();
original.add("item");

// Clone creates a copy
ArrayList<String> copy = (ArrayList<String>) original.clone();
```

**Game Development (Unity, Unreal)**
- **Prefabs** in Unity are prototypes
- Clone prefabs to create game objects

**Database Applications**
```java
// Clone database query configuration
QueryConfig template = createComplexConfig();
QueryConfig query1 = template.clone();
query1.setTable("users");

QueryConfig query2 = template.clone();
query2.setTable("orders");
```

**Graphics/CAD Software**
- Copy/paste functionality uses Prototype
- Duplicate objects in design tools

## When to Use

### Use Prototype When:
✅ **Object creation is expensive** (database access, file loading, complex initialization)
✅ **Many similar objects** needed with slight variations
✅ **Want to avoid subclassing** Factory or Builder
✅ **Runtime object composition** - don't know types at compile time
✅ **Need to preserve object state** for undo/redo

### DON'T Use Prototype When:
❌ **Objects are simple** - `new Object()` is fine
❌ **Few objects needed** - overhead not worth it
❌ **Deep copying is complex** - too many nested objects
❌ **Objects have circular references** - cloning becomes difficult

## Advantages

1. **Performance** - Faster than creating from scratch
2. **Simplicity** - Less code than complex initialization
3. **Flexibility** - Easy to add new prototypes at runtime
4. **Independence** - Clones are independent objects
5. **State preservation** - Clone captures current state

## Disadvantages

1. **Shallow vs Deep** - Easy to get wrong
2. **Circular references** - Difficult to clone
3. **Clone complexity** - Custom clone logic for complex objects
4. **Not always faster** - For simple objects, `new` might be faster

## Common Patterns

### 1. Prototype Registry (Recommended)

```java
public class ShapeCache {
    private static Map<String, Shape> prototypes = new HashMap<>();

    public static void loadCache() {
        Circle circle = new Circle();
        prototypes.put("circle", circle);

        Square square = new Square();
        prototypes.put("square", square);
    }

    public static Shape getShape(String type) {
        return prototypes.get(type).clone();
    }
}

// Usage
Shape myCircle = ShapeCache.getShape("circle");
```

### 2. Copy Constructor

```java
public class Document {
    private String title;
    private List<String> tags;

    // Copy constructor - alternative to clone()
    public Document(Document other) {
        this.title = other.title;
        this.tags = new ArrayList<>(other.tags);  // Deep copy
    }
}

// Usage
Document copy = new Document(original);
```

### 3. Static Factory Method

```java
public class User {
    public static User from(User other) {
        User copy = new User();
        copy.name = other.name;
        copy.email = other.email;
        return copy;
    }
}

// Usage
User copy = User.from(original);
```

## Best Practices

### 1. Always Deep Copy Mutable Fields

```java
@Override
public Document clone() {
    Document cloned = (Document) super.clone();
    // Deep copy all mutable fields!
    cloned.tags = new ArrayList<>(this.tags);
    cloned.metadata = new HashMap<>(this.metadata);
    return cloned;
}
```

### 2. Document Cloning Behavior

```java
/**
 * Creates a deep copy of this document.
 * The cloned document has independent tags and metadata.
 */
@Override
public Document clone() {
    // ...
}
```

### 3. Handle CloneNotSupportedException

```java
@Override
public Shape clone() {
    try {
        return (Shape) super.clone();
    } catch (CloneNotSupportedException e) {
        // This should never happen since we implement Cloneable
        throw new RuntimeException("Clone not supported", e);
    }
}
```

### 4. Consider Immutability

```java
// For immutable objects, shallow copy is safe!
public final class ImmutablePoint implements Cloneable {
    private final int x;
    private final int y;

    @Override
    public ImmutablePoint clone() {
        // Shallow copy is fine - all fields are immutable
        return (ImmutablePoint) super.clone();
    }
}
```

### 5. Use Prototype Registry

Centralize prototype management:
```java
// Better than scattered prototypes everywhere
ShapeCache.loadCache();
Shape s = ShapeCache.getShape("circle");
```

## Testing

```java
@Test
public void testCloning() {
    Circle original = new Circle();
    original.setColor("Red");
    original.setRadius(10);

    Circle cloned = (Circle) original.clone();

    // Verify they're equal but not same object
    assertEquals(original.getColor(), cloned.getColor());
    assertEquals(original.getRadius(), cloned.getRadius());
    assertNotSame(original, cloned);
}

@Test
public void testDeepCopy() {
    Document original = new Document("Title");
    original.addTag("java");

    Document copy = original.deepCopy();
    copy.addTag("tutorial");

    // Verify independence
    assertEquals(1, original.getTags().size());
    assertEquals(2, copy.getTags().size());
}
```

## Common Interview Questions

**Q: What's the difference between Prototype and Factory?**
A: Factory creates new objects from scratch; Prototype creates objects by cloning existing ones.

**Q: When is Prototype pattern useful?**
A: When object creation is expensive (database loading, file I/O, complex initialization) and you need many similar objects.

**Q: What's shallow vs deep copy?**
A: Shallow copy copies the object but shares references to internal objects. Deep copy copies everything, creating independent objects.

**Q: Why not just use copy constructor?**
A: You can! Copy constructor is actually often preferred over `clone()` in modern Java. Both achieve the same goal.

## Running the Example

```bash
# Run the Prototype pattern demonstration
./gradlew runPrototype
```

This will show you:
- Shape cloning from prototype registry
- Performance benefits of cloning vs creating new
- Shallow vs deep copy pitfalls
- Customizing cloned objects

## Related Patterns

- **Factory Method** - Alternative creation pattern
- **Abstract Factory** - Can use Prototype to create products
- **Singleton** - Opposite of Prototype (one instance vs many copies)
- **Memento** - Uses cloning to save state

## Key Takeaways

1. **Clone, Don't Create** - Faster when initialization is expensive
2. **Shallow vs Deep** - Always deep copy mutable fields
3. **Registry Pattern** - Use a cache of prototypes
4. **Real-World Use** - Game development, document templates, configuration objects
5. **Modern Alternative** - Copy constructors are often clearer than `clone()`
6. **Performance** - Significant gains when objects are expensive to create

---

**Author:** Hassan Bazzoun
**Pattern Category:** Creational
**Difficulty Level:** Intermediate ⭐⭐
