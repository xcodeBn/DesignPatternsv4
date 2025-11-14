package com.designpatterns.creational.prototype;

import java.util.HashMap;
import java.util.Map;

/**
 * Shape Cache - Registry of prototype objects.
 * Stores pre-configured shape prototypes and clones them when needed.
 *
 * This is a common implementation of Prototype pattern - using a registry.
 *
 * @author Hassan Bazzoun
 */
public class ShapeCache {

    private static Map<String, Shape> shapeMap = new HashMap<>();

    /**
     * Get a cloned copy of a shape from the cache
     * @param shapeId the ID of the shape prototype
     * @return cloned shape
     */
    public static Shape getShape(String shapeId) {
        Shape cachedShape = shapeMap.get(shapeId);
        if (cachedShape == null) {
            throw new IllegalArgumentException("Shape with ID '" + shapeId + "' not found in cache");
        }
        return cachedShape.clone(); // Return a clone, not the original!
    }

    /**
     * Load prototypes into the cache
     * In real application, this might load from database or configuration
     */
    public static void loadCache() {
        // Create and cache prototypes
        Circle circle = new Circle();
        circle.setId("1");
        shapeMap.put(circle.getId(), circle);

        Square square = new Square();
        square.setId("2");
        shapeMap.put(square.getId(), square);

        Rectangle rectangle = new Rectangle();
        rectangle.setId("3");
        shapeMap.put(rectangle.getId(), rectangle);

        System.out.println("Shape prototypes loaded into cache:");
        System.out.println("  - Circle (ID: 1)");
        System.out.println("  - Square (ID: 2)");
        System.out.println("  - Rectangle (ID: 3)");
    }

    /**
     * Add a custom shape prototype to the cache
     */
    public static void addShape(Shape shape) {
        if (shape.getId() == null) {
            throw new IllegalArgumentException("Shape must have an ID");
        }
        shapeMap.put(shape.getId(), shape);
        System.out.println("Added " + shape.getType() + " to cache with ID: " + shape.getId());
    }

    /**
     * Get all cached shape IDs
     */
    public static void printCache() {
        System.out.println("\nCached Prototypes:");
        System.out.println("-".repeat(50));
        shapeMap.forEach((id, shape) ->
            System.out.println("ID: " + id + " -> " + shape)
        );
    }
}
