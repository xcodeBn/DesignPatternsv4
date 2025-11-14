package com.designpatterns.creational.builder;

/**
 * Demo class demonstrating the Builder pattern.
 * Shows how Builder pattern makes complex object creation clean and readable.
 *
 * @author Hassan Bazzoun
 */
public class BuilderDemo {

    public static void main(String[] args) {
        System.out.println("=== Builder Pattern Demo ===\n");

        // Demo 1: Building HTTP requests
        demonstrateHttpRequestBuilder();

        System.out.println("\n" + "=".repeat(70) + "\n");

        // Demo 2: Building user profiles
        demonstrateUserBuilder();

        System.out.println("\n" + "=".repeat(70) + "\n");

        // Demo 3: Show the problem Builder solves
        demonstrateWhyBuilderIsNeeded();
    }

    /**
     * Demo 1: HTTP Request Builder
     */
    private static void demonstrateHttpRequestBuilder() {
        System.out.println("Demo 1: Building HTTP Requests");
        System.out.println("-".repeat(60));

        System.out.println("\n1. Simple GET request:");
        HttpRequest simpleGet = new HttpRequest.Builder("https://api.example.com/users", "GET")
            .build();
        simpleGet.execute();

        System.out.println("\n2. GET request with query parameters and headers:");
        HttpRequest complexGet = new HttpRequest.Builder("https://api.example.com/users", "GET")
            .addQueryParam("page", "1")
            .addQueryParam("limit", "10")
            .addQueryParam("sort", "name")
            .addHeader("Authorization", "Bearer token123")
            .addHeader("Accept", "application/json")
            .timeout(5000)
            .build();
        complexGet.execute();

        System.out.println("\n3. POST request with body:");
        HttpRequest postRequest = new HttpRequest.Builder("https://api.example.com/users", "POST")
            .contentType("application/json")
            .addHeader("Authorization", "Bearer token123")
            .body("{\n  \"username\": \"johndoe\",\n  \"email\": \"john@example.com\"\n}")
            .timeout(10000)
            .followRedirects(false)
            .userAgent("MyApp/1.0")
            .build();
        postRequest.execute();
    }

    /**
     * Demo 2: User Profile Builder
     */
    private static void demonstrateUserBuilder() {
        System.out.println("Demo 2: Building User Profiles");
        System.out.println("-".repeat(60));

        System.out.println("\n1. Minimal user (only required fields):");
        User minimalUser = new User.Builder("john_doe", "john@example.com")
            .build();
        System.out.println(minimalUser);

        System.out.println("\n2. Complete user profile:");
        User completeUser = new User.Builder("jane_smith", "jane@example.com")
            .firstName("Jane")
            .lastName("Smith")
            .age(28)
            .phone("+1-555-0123")
            .address("123 Main Street")
            .city("New York")
            .country("USA")
            .emailVerified(true)
            .premiumMember(true)
            .build();
        System.out.println(completeUser);

        System.out.println("\n3. Partially filled user:");
        User partialUser = new User.Builder("bob_wilson", "bob@example.com")
            .firstName("Bob")
            .age(35)
            .city("San Francisco")
            .country("USA")
            .premiumMember(false)
            .build();
        System.out.println(partialUser);
    }

    /**
     * Demo 3: Show why Builder is better than alternatives
     */
    private static void demonstrateWhyBuilderIsNeeded() {
        System.out.println("Demo 3: Why Builder Pattern?");
        System.out.println("-".repeat(60));

        System.out.println("\n❌ WITHOUT Builder Pattern - Problems:");
        System.out.println("─".repeat(60));

        System.out.println("\nProblem 1: Telescoping Constructors");
        System.out.println("public User(String username, String email)");
        System.out.println("public User(String username, String email, String firstName)");
        System.out.println("public User(String username, String email, String firstName, String lastName)");
        System.out.println("public User(String username, String email, String firstName, String lastName, int age)");
        System.out.println("// ... 50 more constructors!");
        System.out.println("\nImagine calling: new User(\"john\", \"john@x.com\", null, null, 0, null, \"NY\", null, false, true)");
        System.out.println("Which parameter is which? Hard to read and maintain!");

        System.out.println("\n" + "─".repeat(60));
        System.out.println("Problem 2: JavaBeans Pattern (all setters)");
        System.out.println("User user = new User();");
        System.out.println("user.setUsername(\"john\");");
        System.out.println("user.setEmail(\"john@example.com\");");
        System.out.println("// ... 10 more setters");
        System.out.println("\nProblems:");
        System.out.println("- Object in inconsistent state during construction");
        System.out.println("- Not thread-safe");
        System.out.println("- Mutable (can be changed after creation)");
        System.out.println("- Verbose and ugly");

        System.out.println("\n" + "=".repeat(60));
        System.out.println("✅ WITH Builder Pattern - Benefits:");
        System.out.println("─".repeat(60));

        System.out.println("\nUser user = new User.Builder(\"john_doe\", \"john@example.com\")");
        System.out.println("    .firstName(\"John\")");
        System.out.println("    .lastName(\"Doe\")");
        System.out.println("    .age(30)");
        System.out.println("    .city(\"New York\")");
        System.out.println("    .emailVerified(true)");
        System.out.println("    .build();");

        System.out.println("\nBenefits:");
        System.out.println("✓ Highly readable - clear what each value represents");
        System.out.println("✓ Immutable object - thread-safe");
        System.out.println("✓ Required parameters enforced by constructor");
        System.out.println("✓ Optional parameters have sensible defaults");
        System.out.println("✓ Can validate before building");
        System.out.println("✓ Method chaining creates fluent interface");
        System.out.println("✓ Easy to add new optional parameters without breaking existing code");

        System.out.println("\n" + "─".repeat(60));
        System.out.println("When to use Builder Pattern:");
        System.out.println("✓ Class has many parameters (4+)");
        System.out.println("✓ Most parameters are optional");
        System.out.println("✓ You want immutable objects");
        System.out.println("✓ Readability is important");
        System.out.println("✓ Examples: HTTP clients, SQL queries, configuration objects");
    }
}
