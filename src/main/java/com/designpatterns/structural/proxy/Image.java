package com.designpatterns.structural.proxy;

/**
 * Subject Interface - Defines the common interface for RealImage and ProxyImage
 * This ensures the proxy can be used anywhere the real object is expected
 *
 * @author Hassan Bazzoun
 */
public interface Image {
    /**
     * Display the image
     */
    void display();

    /**
     * Get image metadata
     * @return Image information as a string
     */
    String getImageInfo();
}
