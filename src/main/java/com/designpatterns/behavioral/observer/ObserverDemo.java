package com.designpatterns.behavioral.observer;

/**
 * Demonstration of the Observer design pattern using a weather station example.
 * This class shows how multiple observers automatically get notified when the subject's state changes.
 *
 * The Observer pattern defines a one-to-many dependency between objects so that when one object
 * changes state, all its dependents are notified and updated automatically.
 *
 * @author Hassan Bazzoun
 */
public class ObserverDemo {

    public static void main(String[] args) {
        System.out.println("=== Observer Pattern Demo: Weather Station ===\n");

        // Create the subject (weather data)
        WeatherData weatherData = new WeatherData();

        // Create observers (displays)
        System.out.println("Creating and registering observers...");
        CurrentConditionsDisplay currentDisplay = new CurrentConditionsDisplay(weatherData);
        StatisticsDisplay statisticsDisplay = new StatisticsDisplay(weatherData);
        ForecastDisplay forecastDisplay = new ForecastDisplay(weatherData);

        System.out.println("\n========================================");
        System.out.println("First Weather Update");
        System.out.println("========================================");
        // Simulate new weather measurements
        weatherData.setMeasurements(80.0f, 65.0f, 30.4f);

        System.out.println("\n========================================");
        System.out.println("Second Weather Update");
        System.out.println("========================================");
        // Another update
        weatherData.setMeasurements(82.0f, 70.0f, 29.2f);

        System.out.println("\n========================================");
        System.out.println("Third Weather Update");
        System.out.println("========================================");
        // One more update
        weatherData.setMeasurements(78.0f, 90.0f, 29.2f);

        // Demonstrate removing an observer
        System.out.println("\n========================================");
        System.out.println("Removing Current Conditions Display");
        System.out.println("========================================");
        weatherData.removeObserver(currentDisplay);

        System.out.println("\n========================================");
        System.out.println("Fourth Weather Update (after removal)");
        System.out.println("========================================");
        // This update won't be shown in CurrentConditionsDisplay
        weatherData.setMeasurements(62.0f, 85.0f, 30.1f);

        System.out.println("\n========================================");
        System.out.println("Re-registering Current Conditions Display");
        System.out.println("========================================");
        weatherData.registerObserver(currentDisplay);

        System.out.println("\n========================================");
        System.out.println("Fifth Weather Update (after re-registration)");
        System.out.println("========================================");
        // This update will be shown in all displays again
        weatherData.setMeasurements(70.0f, 75.0f, 30.0f);

        System.out.println("\n=== Demo Complete ===");
    }
}
