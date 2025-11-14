package com.designpatterns.behavioral.observer;

/**
 * Concrete Observer that displays current weather conditions.
 * This observer shows the most recent temperature and humidity readings.
 *
 * @author Hassan Bazzoun
 */
public class CurrentConditionsDisplay implements Observer {
    private float temperature;
    private float humidity;
    private Subject weatherData;

    /**
     * Constructs a CurrentConditionsDisplay and registers it with the subject.
     *
     * @param weatherData the subject to observe
     */
    public CurrentConditionsDisplay(Subject weatherData) {
        this.weatherData = weatherData;
        weatherData.registerObserver(this);
    }

    @Override
    public void update(float temperature, float humidity, float pressure) {
        this.temperature = temperature;
        this.humidity = humidity;
        display();
    }

    /**
     * Displays the current weather conditions.
     */
    public void display() {
        System.out.println("\n--- Current Conditions ---");
        System.out.printf("Temperature: %.1f°F%n", temperature);
        System.out.printf("Humidity: %.1f%%%n", humidity);
    }
}
