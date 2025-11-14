package com.designpatterns.behavioral.observer;

/**
 * Concrete Observer that displays statistical weather data.
 * This observer calculates and shows average, minimum, and maximum temperatures.
 *
 * @author Hassan Bazzoun
 */
public class StatisticsDisplay implements Observer {
    private float maxTemp = Float.MIN_VALUE;
    private float minTemp = Float.MAX_VALUE;
    private float tempSum = 0.0f;
    private int numReadings = 0;
    private Subject weatherData;

    /**
     * Constructs a StatisticsDisplay and registers it with the subject.
     *
     * @param weatherData the subject to observe
     */
    public StatisticsDisplay(Subject weatherData) {
        this.weatherData = weatherData;
        weatherData.registerObserver(this);
    }

    @Override
    public void update(float temperature, float humidity, float pressure) {
        tempSum += temperature;
        numReadings++;

        if (temperature > maxTemp) {
            maxTemp = temperature;
        }

        if (temperature < minTemp) {
            minTemp = temperature;
        }

        display();
    }

    /**
     * Displays the statistical weather data.
     */
    public void display() {
        System.out.println("\n--- Temperature Statistics ---");
        System.out.printf("Average Temperature: %.1f°F%n", (tempSum / numReadings));
        System.out.printf("Maximum Temperature: %.1f°F%n", maxTemp);
        System.out.printf("Minimum Temperature: %.1f°F%n", minTemp);
    }
}
