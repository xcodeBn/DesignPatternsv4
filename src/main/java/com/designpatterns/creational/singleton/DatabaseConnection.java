package com.designpatterns.creational.singleton;

/**
 * Thread-safe Singleton implementation using the Bill Pugh Singleton Design.
 * This is the recommended way to implement Singleton in Java.
 *
 * Real-world use case: Database Connection Manager
 * We want only ONE database connection pool manager in our entire application.
 *
 * @author Hassan Bazzoun
 */
public class DatabaseConnection {

    // Private constructor prevents instantiation from other classes
    private DatabaseConnection() {
        // Simulate expensive initialization (connecting to database)
        System.out.println("Initializing database connection...");
        try {
            Thread.sleep(1000); // Simulate connection time
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Database connection established!");
    }

    /**
     * Bill Pugh Singleton Implementation
     * The inner static class is not loaded until getInstance() is called.
     * This ensures lazy initialization and thread safety without synchronization overhead.
     */
    private static class SingletonHelper {
        // This will be created only when getInstance() is called
        private static final DatabaseConnection INSTANCE = new DatabaseConnection();
    }

    /**
     * Global access point to get the singleton instance
     * @return the single instance of DatabaseConnection
     */
    public static DatabaseConnection getInstance() {
        return SingletonHelper.INSTANCE;
    }

    /**
     * Example business method - execute a query
     */
    public void executeQuery(String query) {
        System.out.println("Executing query: " + query);
    }

    /**
     * Example business method - get connection status
     */
    public String getConnectionStatus() {
        return "Database connection is active and healthy";
    }

    /**
     * Prevent cloning of singleton instance
     */
    @Override
    protected Object clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException("Cannot clone singleton instance");
    }
}
