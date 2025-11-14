package com.designpatterns.structural.facade;

/**
 * Subsystem component - Lights
 * Controls theater lighting with dimming capabilities
 *
 * @author Hassan Bazzoun
 */
public class Lights {
    private int brightness;

    public Lights() {
        this.brightness = 100; // Default full brightness
    }

    public void on() {
        this.brightness = 100;
        System.out.println("Lights: Turning on to full brightness");
    }

    public void off() {
        this.brightness = 0;
        System.out.println("Lights: Turning off");
    }

    public void dim(int level) {
        this.brightness = level;
        System.out.println("Lights: Dimming to " + level + "%");
    }

    public int getBrightness() {
        return brightness;
    }
}
