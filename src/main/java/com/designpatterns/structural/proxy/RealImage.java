package com.designpatterns.structural.proxy;

/**
 * Real Subject - The actual object that does the heavy lifting
 * This represents an expensive operation (loading image from disk)
 *
 * @author Hassan Bazzoun
 */
public class RealImage implements Image {
    private String filename;
    private byte[] imageData;

    /**
     * Constructor that simulates expensive image loading operation
     * @param filename The name of the image file to load
     */
    public RealImage(String filename) {
        this.filename = filename;
        loadImageFromDisk();
    }

    /**
     * Simulates loading image from disk - an expensive operation
     * This could represent loading from disk, network, or database
     */
    private void loadImageFromDisk() {
        System.out.println("Loading image from disk: " + filename);

        // Simulate expensive loading operation
        try {
            Thread.sleep(2000); // Simulate 2 second load time

            // Simulate loading image data (in real scenario, this would be actual file I/O)
            imageData = new byte[1024 * 1024]; // Simulate 1MB image

            System.out.println("Image loaded successfully: " + filename);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Image loading interrupted: " + filename);
        }
    }

    /**
     * Display the image (actual operation on the real object)
     */
    @Override
    public void display() {
        System.out.println("Displaying image: " + filename);
        System.out.println("Image size: " + imageData.length + " bytes");
    }

    /**
     * Get image metadata
     * @return Image information
     */
    @Override
    public String getImageInfo() {
        return "RealImage[filename=" + filename + ", size=" + imageData.length + " bytes]";
    }
}
