package com.designpatterns.behavioral.observer;

/**
 * Observer interface that all concrete observers must implement.
 * This interface defines the update method that gets called when the subject's state changes.
 *
 * @author Hassan Bazzoun
 */
public interface Observer {
    /**
     * Called by the subject when its state changes.
     *
     * @param temperature the current temperature
     * @param humidity the current humidity
     * @param pressure the current pressure
     */
    void update(float temperature, float humidity, float pressure);
}
