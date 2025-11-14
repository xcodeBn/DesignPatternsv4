package com.designpatterns.structural.proxy;

/**
 * Demonstration of the Proxy Design Pattern
 * Shows lazy loading, caching, and access control features
 *
 * @author Hassan Bazzoun
 */
public class ProxyDemo {
    public static void main(String[] args) {
        System.out.println("=== Proxy Design Pattern Demo ===\n");

        // Demonstrate lazy loading
        demonstrateLazyLoading();

        System.out.println("\n" + "=".repeat(60) + "\n");

        // Demonstrate caching
        demonstrateCaching();

        System.out.println("\n" + "=".repeat(60) + "\n");

        // Demonstrate access control
        demonstrateAccessControl();

        System.out.println("\n" + "=".repeat(60) + "\n");

        // Compare with direct instantiation
        compareWithDirectInstantiation();
    }

    /**
     * Demonstrates lazy loading - image is loaded only when display() is called
     */
    private static void demonstrateLazyLoading() {
        System.out.println("*** Demonstrating Lazy Loading ***\n");

        // Creating proxy is fast - no actual image loading
        System.out.println("Step 1: Creating proxy images (fast, no disk I/O)");
        ProxyImage image1 = new ProxyImage("photo1.jpg");
        ProxyImage image2 = new ProxyImage("photo2.jpg");
        ProxyImage image3 = new ProxyImage("photo3.jpg");

        System.out.println("\nStep 2: Doing other work...");
        System.out.println("(Images are not loaded yet, saving time and memory)");

        // Image is loaded only when we actually need it
        System.out.println("\nStep 3: Now we need to display image1:");
        image1.display();

        System.out.println("\nStep 4: image2 and image3 are still not loaded");
        System.out.println("image2 status: " + (image2.isLoaded() ? "LOADED" : "NOT LOADED"));
        System.out.println("image3 status: " + (image3.isLoaded() ? "LOADED" : "NOT LOADED"));
    }

    /**
     * Demonstrates caching - image is loaded once and reused
     */
    private static void demonstrateCaching() {
        System.out.println("*** Demonstrating Caching ***\n");

        ProxyImage image = new ProxyImage("vacation.jpg");

        System.out.println("First display (will load from disk):");
        image.display();

        System.out.println("\nSecond display (uses cached instance):");
        image.display();

        System.out.println("\nThird display (still using cached instance):");
        image.display();

        System.out.println("\nBenefit: Image loaded once, displayed three times!");
    }

    /**
     * Demonstrates access control - proxy tracks access and can enforce rules
     */
    private static void demonstrateAccessControl() {
        System.out.println("*** Demonstrating Access Control ***\n");

        ProxyImage image = new ProxyImage("confidential.jpg");

        // Check metadata without loading the image
        System.out.println("Getting info without loading image:");
        System.out.println(image.getImageInfo());

        // Access the image multiple times
        System.out.println("\nAccessing image multiple times:");
        image.display();
        image.display();
        image.display();

        // Check statistics
        System.out.println("\nAccess Statistics:");
        System.out.println("Total accesses: " + image.getAccessCount());
        System.out.println("Is loaded: " + image.isLoaded());
        System.out.println("Full info: " + image.getImageInfo());

        System.out.println("\nNote: Proxy could enforce access limits, logging, authentication, etc.");
    }

    /**
     * Compares proxy approach with direct instantiation
     */
    private static void compareWithDirectInstantiation() {
        System.out.println("*** Comparison: Proxy vs Direct Instantiation ***\n");

        System.out.println("Scenario: Creating 5 image objects, but only displaying 2\n");

        // Using Proxy (lazy loading)
        System.out.println("--- Using Proxy (Lazy Loading) ---");
        long proxyStartTime = System.currentTimeMillis();

        ProxyImage[] proxyImages = new ProxyImage[5];
        for (int i = 0; i < 5; i++) {
            proxyImages[i] = new ProxyImage("image" + i + ".jpg");
        }
        System.out.println("All proxies created instantly!\n");

        // Only display 2 images
        System.out.println("Displaying only 2 images:");
        proxyImages[0].display();
        proxyImages[2].display();

        long proxyEndTime = System.currentTimeMillis();
        long proxyTime = proxyEndTime - proxyStartTime;

        System.out.println("\n--- Summary ---");
        System.out.println("With Proxy:");
        System.out.println("  - 5 proxies created (instant)");
        System.out.println("  - Only 2 real images loaded (4 seconds)");
        System.out.println("  - Total time: ~" + proxyTime + "ms");
        System.out.println("  - Memory saved: 3 unloaded images");

        System.out.println("\nWithout Proxy (direct instantiation):");
        System.out.println("  - Would load all 5 images immediately");
        System.out.println("  - Would take ~10 seconds");
        System.out.println("  - Would waste memory on unused images");
        System.out.println("\nProxybenefit: ~60% time saved, ~60% memory saved!");
    }
}
