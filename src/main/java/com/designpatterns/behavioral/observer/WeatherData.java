package com.designpatterns.behavioral.observer;

import java.util.ArrayList;
import java.util.List;

/**
 * Concrete Subject that maintains weather data and notifies observers when measurements change.
 * This class implements the Subject interface and manages a list of observers.
 *
 * @author Hassan Bazzoun
 */
public class WeatherData implements Subject {
    private List<Observer> observers;
    private float temperature;
    private float humidity;
    private float pressure;

    /**
     * Constructs a new WeatherData object with an empty observer list.
     */
    public WeatherData() {
        observers = new ArrayList<>();
    }

    @Override
    public void registerObserver(Observer observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
            System.out.println("Observer registered: " + observer.getClass().getSimpleName());
        }
    }

    @Override
    public void removeObserver(Observer observer) {
        if (observers.remove(observer)) {
            System.out.println("Observer removed: " + observer.getClass().getSimpleName());
        }
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(temperature, humidity, pressure);
        }
    }

    /**
     * Called when new weather measurements are available.
     * This method triggers notification to all registered observers.
     */
    public void measurementsChanged() {
        notifyObservers();
    }

    /**
     * Sets new weather measurements and notifies observers.
     *
     * @param temperature the new temperature in Fahrenheit
     * @param humidity the new humidity percentage
     * @param pressure the new barometric pressure
     */
    public void setMeasurements(float temperature, float humidity, float pressure) {
        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;
        measurementsChanged();
    }

    /**
     * Gets the current temperature.
     *
     * @return the current temperature
     */
    public float getTemperature() {
        return temperature;
    }

    /**
     * Gets the current humidity.
     *
     * @return the current humidity
     */
    public float getHumidity() {
        return humidity;
    }

    /**
     * Gets the current pressure.
     *
     * @return the current pressure
     */
    public float getPressure() {
        return pressure;
    }
}
