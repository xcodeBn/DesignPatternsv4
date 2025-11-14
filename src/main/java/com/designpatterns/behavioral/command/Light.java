package com.designpatterns.behavioral.command;

/**
 * Light - Receiver Class
 * Represents a smart light that can be turned on/off and dimmed.
 *
 * @author Hassan Bazzoun
 */
public class Light {
    private String location;
    private boolean isOn;
    private int brightness; // 0-100

    public Light(String location) {
        this.location = location;
        this.isOn = false;
        this.brightness = 0;
    }

    public void on() {
        isOn = true;
        brightness = 100;
        System.out.println(location + " light is ON at " + brightness + "% brightness");
    }

    public void off() {
        isOn = false;
        brightness = 0;
        System.out.println(location + " light is OFF");
    }

    public void dim(int level) {
        if (level >= 0 && level <= 100) {
            brightness = level;
            if (level > 0) {
                isOn = true;
                System.out.println(location + " light dimmed to " + brightness + "%");
            } else {
                isOn = false;
                System.out.println(location + " light is OFF");
            }
        }
    }

    public boolean isOn() {
        return isOn;
    }

    public int getBrightness() {
        return brightness;
    }

    public String getLocation() {
        return location;
    }
}
