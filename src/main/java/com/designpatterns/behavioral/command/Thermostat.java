package com.designpatterns.behavioral.command;

/**
 * Thermostat - Receiver Class
 * Represents a smart thermostat that controls temperature.
 *
 * @author Hassan Bazzoun
 */
public class Thermostat {
    private String location;
    private int temperature; // in Celsius
    private static final int MIN_TEMP = 16;
    private static final int MAX_TEMP = 30;

    public Thermostat(String location) {
        this.location = location;
        this.temperature = 20; // Default room temperature
    }

    public void setTemperature(int temperature) {
        if (temperature >= MIN_TEMP && temperature <= MAX_TEMP) {
            int oldTemp = this.temperature;
            this.temperature = temperature;
            System.out.println(location + " thermostat temperature changed from "
                             + oldTemp + "°C to " + temperature + "°C");
        } else {
            System.out.println("Temperature out of range. Must be between "
                             + MIN_TEMP + "°C and " + MAX_TEMP + "°C");
        }
    }

    public void increaseTemperature() {
        if (temperature < MAX_TEMP) {
            temperature++;
            System.out.println(location + " thermostat increased to " + temperature + "°C");
        } else {
            System.out.println(location + " thermostat already at maximum temperature");
        }
    }

    public void decreaseTemperature() {
        if (temperature > MIN_TEMP) {
            temperature--;
            System.out.println(location + " thermostat decreased to " + temperature + "°C");
        } else {
            System.out.println(location + " thermostat already at minimum temperature");
        }
    }

    public int getTemperature() {
        return temperature;
    }

    public String getLocation() {
        return location;
    }
}
