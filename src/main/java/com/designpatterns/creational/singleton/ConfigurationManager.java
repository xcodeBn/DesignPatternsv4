package com.designpatterns.creational.singleton;

import java.util.HashMap;
import java.util.Map;

/**
 * Another Singleton example: Application Configuration Manager
 * Uses eager initialization approach.
 *
 * This is simpler but the instance is created at class loading time,
 * whether you need it or not.
 *
 * @author Hassan Bazzoun
 */
public class ConfigurationManager {

    // Eager initialization - instance created at class loading
    private static final ConfigurationManager INSTANCE = new ConfigurationManager();

    // Configuration storage
    private final Map<String, String> configurations;

    // Private constructor
    private ConfigurationManager() {
        System.out.println("Loading application configurations...");
        configurations = new HashMap<>();
        loadDefaultConfigurations();
    }

    /**
     * Get the singleton instance
     */
    public static ConfigurationManager getInstance() {
        return INSTANCE;
    }

    /**
     * Load default configurations
     */
    private void loadDefaultConfigurations() {
        configurations.put("app.name", "Design Patterns Demo");
        configurations.put("app.version", "1.0.0");
        configurations.put("app.environment", "development");
        configurations.put("max.connections", "100");
        configurations.put("timeout.seconds", "30");
    }

    /**
     * Get a configuration value
     */
    public String getConfig(String key) {
        return configurations.getOrDefault(key, "Configuration not found");
    }

    /**
     * Set a configuration value
     */
    public void setConfig(String key, String value) {
        configurations.put(key, value);
        System.out.println("Configuration updated: " + key + " = " + value);
    }

    /**
     * Get all configurations
     */
    public Map<String, String> getAllConfigurations() {
        return new HashMap<>(configurations); // Return a copy to maintain encapsulation
    }
}
