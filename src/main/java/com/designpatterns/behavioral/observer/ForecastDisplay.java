package com.designpatterns.behavioral.observer;

/**
 * Concrete Observer that displays a simple weather forecast.
 * This observer predicts weather changes based on barometric pressure trends.
 *
 * @author Hassan Bazzoun
 */
public class ForecastDisplay implements Observer {
    private float currentPressure = 29.92f;
    private float lastPressure;
    private Subject weatherData;

    /**
     * Constructs a ForecastDisplay and registers it with the subject.
     *
     * @param weatherData the subject to observe
     */
    public ForecastDisplay(Subject weatherData) {
        this.weatherData = weatherData;
        weatherData.registerObserver(this);
    }

    @Override
    public void update(float temperature, float humidity, float pressure) {
        lastPressure = currentPressure;
        currentPressure = pressure;
        display();
    }

    /**
     * Displays the weather forecast based on pressure trends.
     */
    public void display() {
        System.out.println("\n--- Weather Forecast ---");
        if (currentPressure > lastPressure) {
            System.out.println("Improving weather on the way!");
        } else if (currentPressure == lastPressure) {
            System.out.println("More of the same weather expected.");
        } else if (currentPressure < lastPressure) {
            System.out.println("Watch out for cooler, rainy weather.");
        }
    }
}
