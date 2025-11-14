# Builder Pattern

## What is it?

The Builder pattern is used to **construct complex objects step by step**. It separates the construction of a complex object from its representation, allowing the same construction process to create different representations.

Think of it like building a custom pizza: You start with a base, then add toppings one by one (cheese, pepperoni, mushrooms, etc.), and finally bake it. Each customer can choose different toppings, but the building process is the same.

## Why do we need it?

### The Problem

Imagine creating an HTTP request object with many parameters:

```java
// ❌ Telescoping Constructor Anti-Pattern
public HttpRequest(String url, String method, String body, Map<String, String> headers,
                   int timeout, boolean followRedirects, String userAgent, String contentType) {
    // ...
}

// Nightmare to use! Which parameter is which?
HttpRequest request = new HttpRequest(
    "https://api.com",
    "POST",
    "{\"name\":\"John\"}",
    headers,
    5000,
    true,
    "MyApp/1.0",
    "application/json"
);
```

**Problems:**
1. **Hard to read** - What does `true` mean? What's `5000`?
2. **Error-prone** - Easy to mix up parameter order
3. **Not flexible** - Must provide ALL parameters even if optional
4. **Hard to maintain** - Adding parameters breaks existing code

**Alternative: JavaBeans Pattern (Setters)**

```java
// ❌ JavaBeans Pattern
HttpRequest request = new HttpRequest();
request.setUrl("https://api.com");
request.setMethod("POST");
request.setBody("{\"name\":\"John\"}");
request.setTimeout(5000);
// ... many more setters
```

**Problems:**
1. **Mutable** - Object can be changed after creation (not thread-safe)
2. **Inconsistent state** - Object usable before fully constructed
3. **Verbose** - Many lines of code
4. **No validation** - Can't validate until all setters called

### The Solution: Builder Pattern

```java
// ✅ Builder Pattern
HttpRequest request = new HttpRequest.Builder("https://api.com", "POST")
    .body("{\"name\":\"John\"}")
    .contentType("application/json")
    .timeout(5000)
    .userAgent("MyApp/1.0")
    .build();
```

**Benefits:**
- **Readable** - Clear what each parameter means
- **Flexible** - Only set what you need
- **Immutable** - Object can't be changed after construction
- **Safe** - Required parameters enforced, validation before build
- **Fluent** - Method chaining creates natural language flow

## How does it work?

### Key Components

1. **Product** - The complex object being built (`HttpRequest`, `User`)
2. **Builder** - Inner static class that builds the product
3. **Fluent Interface** - Methods return `this` to enable chaining
4. **Build Method** - Final step that constructs and returns the product

### Structure

```java
public class Product {
    // Final fields (immutable)
    private final String requiredParam;
    private final String optionalParam;

    // Private constructor - only Builder can call
    private Product(Builder builder) {
        this.requiredParam = builder.requiredParam;
        this.optionalParam = builder.optionalParam;
    }

    // Static inner Builder class
    public static class Builder {
        // Required parameters in constructor
        private final String requiredParam;

        // Optional parameters with defaults
        private String optionalParam = "default";

        public Builder(String requiredParam) {
            this.requiredParam = requiredParam;
        }

        // Fluent methods return this
        public Builder optionalParam(String val) {
            this.optionalParam = val;
            return this; // Method chaining!
        }

        // Build method creates the product
        public Product build() {
            // Validation here
            return new Product(this);
        }
    }
}
```

### Usage Flow

```java
Product product = new Product.Builder("required")  // 1. Create builder
    .optionalParam("value")                        // 2. Set optional params
    .anotherParam("another")                       // 3. Method chaining
    .build();                                      // 4. Build final object
```

## Real-World Examples

### In This Repository

**1. HTTP Request Builder**
```java
HttpRequest request = new HttpRequest.Builder("https://api.example.com/users", "GET")
    .addQueryParam("page", "1")
    .addQueryParam("limit", "10")
    .addHeader("Authorization", "Bearer token123")
    .timeout(5000)
    .followRedirects(true)
    .build();
```

**2. User Profile Builder**
```java
User user = new User.Builder("john_doe", "john@example.com")
    .firstName("John")
    .lastName("Doe")
    .age(30)
    .city("New York")
    .premiumMember(true)
    .build();
```

### In Real Applications

**StringBuilder (Java Standard Library)**
```java
String result = new StringBuilder()
    .append("Hello")
    .append(" ")
    .append("World")
    .toString();
```

**OkHttp (Popular HTTP client)**
```java
Request request = new Request.Builder()
    .url("https://api.example.com")
    .header("Authorization", "Bearer token")
    .post(body)
    .build();
```

**Retrofit (REST client)**
```java
Retrofit retrofit = new Retrofit.Builder()
    .baseUrl("https://api.example.com")
    .addConverterFactory(GsonConverterFactory.create())
    .client(okHttpClient)
    .build();
```

**Room Database (Android)**
```java
Room.databaseBuilder(context, AppDatabase.class, "database-name")
    .fallbackToDestructiveMigration()
    .enableMultiInstanceInvalidation()
    .build();
```

## When to Use

### Use Builder When:
✅ Class has **4+ parameters**, especially if most are optional
✅ You want **immutable objects**
✅ **Readability** is important
✅ Object creation is **complex** (validation, defaults, etc.)
✅ Creating **configuration objects**, HTTP requests, SQL queries

### DON'T Use Builder When:
❌ Class has **few parameters** (1-3) - simple constructor is fine
❌ All parameters are **required** - constructor is simpler
❌ Object is **simple** - Builder adds unnecessary complexity

## Advantages

1. **Readability** - Self-documenting code
2. **Immutability** - Thread-safe objects
3. **Flexibility** - Optional parameters easy to handle
4. **Validation** - Validate before building
5. **Default Values** - Sensible defaults for optional params
6. **Maintainability** - Easy to add new optional parameters

## Disadvantages

1. **Verbose** - More code to write (but worth it for complex objects)
2. **Duplication** - Builder duplicates product fields
3. **Memory** - Extra builder object created (though temporary)

## Common Variations

### 1. Classic Builder (What we use)

```java
public class Product {
    private final String param;

    private Product(Builder builder) {
        this.param = builder.param;
    }

    public static class Builder {
        private String param;

        public Builder param(String val) {
            this.param = val;
            return this;
        }

        public Product build() {
            return new Product(this);
        }
    }
}
```

### 2. Lombok's @Builder (Code generation)

```java
import lombok.Builder;

@Builder
public class Product {
    private String param1;
    private String param2;
    // Lombok generates the builder for you!
}

// Usage
Product p = Product.builder()
    .param1("value")
    .param2("value")
    .build();
```

### 3. Step Builder (Type-safe stages)

```java
// Ensures methods called in correct order
Product p = ProductBuilder
    .start()
    .requiredParam("value")  // Must be called first
    .optionalParam("value")  // Can be called
    .build();               // Final step
```

## Best Practices

### 1. Required Parameters in Constructor

```java
// ✅ Good - required params in constructor
public Builder(String url, String method) {
    this.url = url;
    this.method = method;
}

// ❌ Bad - all params optional, easy to forget required ones
public Builder() { }
```

### 2. Validation in Build Method

```java
public Product build() {
    if (url == null || url.isEmpty()) {
        throw new IllegalStateException("URL is required");
    }
    if (timeout < 0) {
        throw new IllegalStateException("Timeout must be positive");
    }
    return new Product(this);
}
```

### 3. Make Product Immutable

```java
// ✅ Good - final fields, no setters
private final String url;

// ❌ Bad - mutable, defeats purpose
private String url;
public void setUrl(String url) { ... }
```

### 4. Use Descriptive Method Names

```java
// ✅ Good
.timeout(5000)
.followRedirects(true)

// ❌ Bad
.setTimeout(5000)
.setFollowRedirects(true)
```

### 5. Return Copies from Getters

```java
public Map<String, String> getHeaders() {
    return new HashMap<>(headers); // Defensive copy
}
```

## Testing with Builder

Builder pattern makes testing easier:

```java
@Test
public void testHttpRequest() {
    // Easy to create test objects with exact data you need
    HttpRequest request = new HttpRequest.Builder("https://test.com", "GET")
        .timeout(1000)
        .build();

    assertEquals("https://test.com", request.getUrl());
    assertEquals(1000, request.getTimeout());
}

@Test
public void testValidation() {
    // Easy to test validation
    assertThrows(IllegalStateException.class, () ->
        new User.Builder("", "invalid-email").build()
    );
}
```

## Common Interview Questions

**Q: What's the difference between Builder and Factory patterns?**
A: Factory creates objects in one step; Builder creates complex objects step-by-step with a fluent interface.

**Q: Why not just use constructors with many parameters?**
A: Builder is more readable, flexible with optional parameters, and creates immutable objects safely.

**Q: Is Builder pattern still relevant in 2025?**
A: Absolutely! It's used everywhere: HTTP clients, database builders, configuration objects, test data builders.

**Q: What about Lombok's @Builder?**
A: Great for reducing boilerplate! But understanding the pattern is important for when you can't use Lombok.

## Running the Example

```bash
# Run the Builder pattern demonstration
./gradlew runBuilder
```

This will show you:
- Building HTTP requests with various configurations
- Creating user profiles with optional fields
- Why Builder is better than alternatives
- Real-world usage scenarios

## Related Patterns

- **Factory Method** - Creates objects in one step, Builder creates step-by-step
- **Prototype** - Alternative creation pattern using cloning
- **Fluent Interface** - Design style used by Builder
- **Abstract Factory** - Can use Builder to create products

## Key Takeaways

1. **Complex Objects** - Use Builder for objects with many parameters
2. **Immutability** - Builder creates immutable, thread-safe objects
3. **Readability** - Fluent interface makes code self-documenting
4. **Flexibility** - Easy to add optional parameters
5. **Validation** - Validate before building ensures object integrity
6. **Real-World** - Widely used in HTTP clients, databases, configuration

---

**Author:** Hassan Bazzoun
**Pattern Category:** Creational
**Difficulty Level:** Intermediate ⭐⭐
