package com.designpatterns.structural.proxy;

/**
 * Proxy - Controls access to the RealImage and provides lazy loading
 * The proxy delays the creation of the expensive RealImage object until it's actually needed
 *
 * Benefits:
 * 1. Lazy Initialization - Object created only when needed
 * 2. Caching - Once loaded, the same instance is reused
 * 3. Access Control - Can add authentication, logging, etc.
 * 4. Performance - Saves memory and time if object is never used
 *
 * @author Hassan Bazzoun
 */
public class ProxyImage implements Image {
    private String filename;
    private RealImage realImage;
    private int accessCount = 0;

    /**
     * Constructor - Note: Does NOT load the image yet (lazy loading)
     * @param filename The name of the image file
     */
    public ProxyImage(String filename) {
        this.filename = filename;
        System.out.println("ProxyImage created for: " + filename + " (Image not loaded yet)");
    }

    /**
     * Display the image - Creates RealImage only on first access (lazy loading)
     * Subsequent calls reuse the already loaded RealImage (caching)
     */
    @Override
    public void display() {
        // Lazy loading: Create RealImage only when needed
        if (realImage == null) {
            System.out.println("\n[Proxy] First access - Loading real image...");
            realImage = new RealImage(filename);
        } else {
            System.out.println("\n[Proxy] Using cached image (no reload needed)");
        }

        // Access control: Track usage
        accessCount++;
        System.out.println("[Proxy] Access count: " + accessCount);

        // Delegate to real object
        realImage.display();
    }

    /**
     * Get image metadata - Can return info without loading the actual image
     * @return Image information
     */
    @Override
    public String getImageInfo() {
        if (realImage == null) {
            return "ProxyImage[filename=" + filename + ", status=NOT_LOADED, accessCount=" + accessCount + "]";
        } else {
            return "ProxyImage[filename=" + filename + ", status=LOADED, accessCount=" + accessCount + ", " + realImage.getImageInfo() + "]";
        }
    }

    /**
     * Check if the real image has been loaded
     * @return true if loaded, false otherwise
     */
    public boolean isLoaded() {
        return realImage != null;
    }

    /**
     * Get the number of times this image has been accessed
     * @return access count
     */
    public int getAccessCount() {
        return accessCount;
    }
}
