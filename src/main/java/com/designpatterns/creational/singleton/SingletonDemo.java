package com.designpatterns.creational.singleton;

/**
 * Demo class to demonstrate the Singleton pattern in action.
 * Shows realistic use cases of Singleton pattern.
 *
 * @author Hassan Bazzoun
 */
public class SingletonDemo {

    public static void main(String[] args) {
        System.out.println("=== Singleton Pattern Demo ===\n");

        // Demo 1: Database Connection Singleton
        demonstrateDatabaseConnection();

        System.out.println("\n" + "=".repeat(50) + "\n");

        // Demo 2: Configuration Manager Singleton
        demonstrateConfigurationManager();

        System.out.println("\n" + "=".repeat(50) + "\n");

        // Demo 3: Proving it's the same instance
        proveSingletonBehavior();
    }

    /**
     * Demonstrates database connection singleton
     */
    private static void demonstrateDatabaseConnection() {
        System.out.println("Demo 1: Database Connection Singleton");
        System.out.println("-".repeat(40));

        System.out.println("\n1. First call to getInstance() - will create the instance");
        DatabaseConnection db1 = DatabaseConnection.getInstance();

        System.out.println("\n2. Executing query with first reference");
        db1.executeQuery("SELECT * FROM users WHERE id = 1");

        System.out.println("\n3. Second call to getInstance() - should return same instance");
        DatabaseConnection db2 = DatabaseConnection.getInstance();

        System.out.println("\n4. Executing query with second reference");
        db2.executeQuery("INSERT INTO users (name, email) VALUES ('John', 'john@example.com')");

        System.out.println("\n5. Are both references pointing to same instance?");
        System.out.println("db1 == db2: " + (db1 == db2)); // Should be true
        System.out.println("db1.hashCode(): " + db1.hashCode());
        System.out.println("db2.hashCode(): " + db2.hashCode());
    }

    /**
     * Demonstrates configuration manager singleton
     */
    private static void demonstrateConfigurationManager() {
        System.out.println("Demo 2: Configuration Manager Singleton");
        System.out.println("-".repeat(40));

        System.out.println("\n1. Getting configuration manager instance");
        ConfigurationManager config1 = ConfigurationManager.getInstance();

        System.out.println("\n2. Reading default configurations:");
        System.out.println("App Name: " + config1.getConfig("app.name"));
        System.out.println("App Version: " + config1.getConfig("app.version"));
        System.out.println("Environment: " + config1.getConfig("app.environment"));

        System.out.println("\n3. Updating configuration");
        config1.setConfig("app.environment", "production");

        System.out.println("\n4. Getting another reference to config manager");
        ConfigurationManager config2 = ConfigurationManager.getInstance();

        System.out.println("\n5. Reading updated configuration from second reference:");
        System.out.println("Environment: " + config2.getConfig("app.environment"));
        System.out.println("(Notice it reflects the change made via config1)");
    }

    /**
     * Proves that singleton maintains single instance across multiple calls
     */
    private static void proveSingletonBehavior() {
        System.out.println("Demo 3: Proving Singleton Behavior");
        System.out.println("-".repeat(40));

        System.out.println("\n1. Creating 5 references to DatabaseConnection");
        DatabaseConnection[] connections = new DatabaseConnection[5];

        for (int i = 0; i < 5; i++) {
            connections[i] = DatabaseConnection.getInstance();
            System.out.println("Reference " + (i + 1) + " hashCode: " + connections[i].hashCode());
        }

        System.out.println("\n2. Verifying all references point to same instance:");
        boolean allSame = true;
        for (int i = 1; i < 5; i++) {
            if (connections[i] != connections[0]) {
                allSame = false;
                break;
            }
        }
        System.out.println("All references identical: " + allSame);

        System.out.println("\n3. Memory efficiency:");
        System.out.println("Instead of 5 database connections, we have only 1!");
        System.out.println("This saves memory and ensures consistent state across the application.");
    }
}
