package com.designpatterns.creational.prototype;

/**
 * Demo class demonstrating the Prototype pattern.
 * Shows how to clone objects instead of creating new ones from scratch.
 *
 * @author Hassan Bazzoun
 */
public class PrototypeDemo {

    public static void main(String[] args) {
        System.out.println("=== Prototype Pattern Demo ===\n");

        // Demo 1: Basic cloning with Shape Cache
        demonstrateShapeCloning();

        System.out.println("\n" + "=".repeat(70) + "\n");

        // Demo 2: Performance benefit of cloning
        demonstratePerformanceBenefit();

        System.out.println("\n" + "=".repeat(70) + "\n");

        // Demo 3: Deep copy vs Shallow copy
        demonstrateDeepVsShallowCopy();

        System.out.println("\n" + "=".repeat(70) + "\n");

        // Demo 4: Customizing cloned objects
        demonstrateCustomization();
    }

    /**
     * Demo 1: Basic shape cloning from cache
     */
    private static void demonstrateShapeCloning() {
        System.out.println("Demo 1: Shape Cloning from Prototype Registry");
        System.out.println("-".repeat(60));

        // Load prototypes into cache
        ShapeCache.loadCache();
        ShapeCache.printCache();

        System.out.println("\n1. Cloning a Circle:");
        Shape clonedCircle = ShapeCache.getShape("1");
        clonedCircle.draw();

        System.out.println("\n2. Cloning a Square:");
        Shape clonedSquare = ShapeCache.getShape("2");
        clonedSquare.draw();

        System.out.println("\n3. Cloning a Rectangle:");
        Shape clonedRectangle = ShapeCache.getShape("3");
        clonedRectangle.draw();

        System.out.println("\nKey Point: We created 3 shapes without using 'new' keyword!");
        System.out.println("We cloned them from pre-configured prototypes.");
    }

    /**
     * Demo 2: Show performance benefit of cloning
     */
    private static void demonstratePerformanceBenefit() {
        System.out.println("Demo 2: Performance Benefit of Cloning");
        System.out.println("-".repeat(60));

        System.out.println("\nScenario: Game with thousands of enemy characters");
        System.out.println("Each enemy has complex initialization (load textures, animations, etc.)");

        // Simulate expensive object creation
        System.out.println("\nCreating first enemy (expensive - loads resources):");
        long start = System.currentTimeMillis();
        Circle enemy1 = new Circle();
        enemy1.setColor("Red");
        simulateExpensiveInitialization();
        long timeNew = System.currentTimeMillis() - start;
        System.out.println("Time taken: " + timeNew + "ms");

        // Cloning is much faster!
        System.out.println("\nCloning 1000 enemies from prototype (fast):");
        start = System.currentTimeMillis();
        for (int i = 0; i < 1000; i++) {
            Circle clone = (Circle) enemy1.clone();
            // Just customize position
            clone.setX(i * 10);
            clone.setY(i * 5);
        }
        long timeClone = System.currentTimeMillis() - start;
        System.out.println("Time taken: " + timeClone + "ms");

        System.out.println("\nResult: Cloning is " +
            (timeNew / Math.max(timeClone, 1)) + "x faster!");
        System.out.println("✓ Prototype pattern avoids expensive re-initialization");
    }

    /**
     * Simulate expensive initialization (loading resources, database calls, etc.)
     */
    private static void simulateExpensiveInitialization() {
        System.out.println("  - Loading textures...");
        System.out.println("  - Loading animations...");
        System.out.println("  - Initializing AI...");
        System.out.println("  - Loading sound effects...");
        try {
            Thread.sleep(100); // Simulate delay
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    /**
     * Demo 3: Shallow vs Deep copy
     */
    private static void demonstrateDeepVsShallowCopy() {
        System.out.println("Demo 3: Deep Copy vs Shallow Copy");
        System.out.println("-".repeat(60));

        System.out.println("\n⚠️  WARNING: Shallow Copy Pitfall\n");

        // Create original document
        Document original = new Document("Design Patterns", "A guide to design patterns");
        original.addTag("programming");
        original.addTag("java");

        System.out.println("Original document:");
        System.out.println(original);

        // Shallow copy - shares the tags list!
        System.out.println("\n1. Creating SHALLOW copy:");
        Document shallowCopy = original.shallowCopy();
        shallowCopy.setTitle("Design Patterns (Copy)");
        System.out.println("Shallow copy: " + shallowCopy);

        System.out.println("\n2. Adding tag to shallow copy:");
        shallowCopy.addTag("tutorial");

        System.out.println("\nOriginal document after modification:");
        System.out.println(original);
        System.out.println("\n❌ PROBLEM: Original was modified! Tags are shared!");

        System.out.println("\n" + "-".repeat(60));
        System.out.println("✅ SOLUTION: Deep Copy\n");

        // Deep copy - independent tags list
        Document deepCopy = original.deepCopy();
        deepCopy.setTitle("Design Patterns (Deep Copy)");
        deepCopy.addTag("advanced");

        System.out.println("Deep copy: " + deepCopy);
        System.out.println("\nOriginal after deep copy modification:");
        System.out.println(original);
        System.out.println("\n✓ Original unchanged! Deep copy is independent!");
    }

    /**
     * Demo 4: Customizing cloned objects
     */
    private static void demonstrateCustomization() {
        System.out.println("Demo 4: Customizing Cloned Objects");
        System.out.println("-".repeat(60));

        System.out.println("\nScenario: Creating multiple variations of a shape");

        // Get prototype
        Shape circlePrototype = ShapeCache.getShape("1");

        // Create variations by cloning and customizing
        System.out.println("\n1. Small red circle:");
        Circle smallRed = (Circle) circlePrototype.clone();
        smallRed.setColor("Red");
        smallRed.setRadius(5);
        smallRed.setX(10);
        smallRed.setY(10);
        System.out.println(smallRed);

        System.out.println("\n2. Large blue circle:");
        Circle largBlue = (Circle) circlePrototype.clone();
        largBlue.setColor("Blue");
        largBlue.setRadius(15);
        largBlue.setX(50);
        largBlue.setY(50);
        System.out.println(largBlue);

        System.out.println("\n3. Medium green circle:");
        Circle mediumGreen = (Circle) circlePrototype.clone();
        mediumGreen.setColor("Green");
        mediumGreen.setRadius(10);
        mediumGreen.setX(30);
        mediumGreen.setY(30);
        System.out.println(mediumGreen);

        System.out.println("\nBenefit: Started with one prototype, created 3 customized variations");
        System.out.println("✓ Fast creation");
        System.out.println("✓ Consistent base configuration");
        System.out.println("✓ Easy customization");
    }
}
