package com.designpatterns.creational.abstractfactory;

/**
 * Demo for Abstract Factory pattern
 *
 * @author Hassan Bazzoun
 */
public class AbstractFactoryDemo {

    public static void main(String[] args) {
        System.out.println("=== Abstract Factory Pattern Demo ===\n");

        // Demo 1: Windows Application
        demonstrateWindowsApp();

        System.out.println("\n" + "=".repeat(70) + "\n");

        // Demo 2: Mac Application
        demonstrateMacApp();

        System.out.println("\n" + "=".repeat(70) + "\n");

        // Demo 3: Runtime factory selection
        demonstrateRuntimeSelection();
    }

    private static void demonstrateWindowsApp() {
        System.out.println("Demo 1: Windows Application");
        System.out.println("-".repeat(60));

        UIFactory factory = new WindowsFactory();
        Application app = new Application(factory);

        app.render();
        app.interact();
    }

    private static void demonstrateMacApp() {
        System.out.println("Demo 2: Mac Application");
        System.out.println("-".repeat(60));

        UIFactory factory = new MacFactory();
        Application app = new Application(factory);

        app.render();
        app.interact();
    }

    private static void demonstrateRuntimeSelection() {
        System.out.println("Demo 3: Runtime Factory Selection");
        System.out.println("-".repeat(60));

        // Detect OS and create appropriate factory
        String os = System.getProperty("os.name").toLowerCase();
        System.out.println("Detected OS: " + os);

        UIFactory factory;
        if (os.contains("win")) {
            System.out.println("Using Windows Factory");
            factory = new WindowsFactory();
        } else if (os.contains("mac")) {
            System.out.println("Using Mac Factory");
            factory = new MacFactory();
        } else {
            System.out.println("Using default (Mac) Factory");
            factory = new MacFactory();
        }

        Application app = new Application(factory);
        app.render();

        System.out.println("\n✓ Abstract Factory enables platform-specific UI");
        System.out.println("✓ Application code stays the same");
        System.out.println("✓ Easy to add new platforms (Linux, Mobile, etc.)");
    }
}
