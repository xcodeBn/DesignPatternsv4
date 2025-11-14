# Observer Design Pattern

## Overview

The Observer pattern is a behavioral design pattern that defines a one-to-many dependency between objects. When one object (the subject) changes state, all its dependents (observers) are notified and updated automatically. This pattern is also known as the Publish-Subscribe pattern.

## Author
Hassan Bazzoun

## Intent

- Define a one-to-many dependency between objects so that when one object changes state, all its dependents are notified and updated automatically
- Allow objects to be loosely coupled while maintaining consistency between related objects
- Enable a subscription mechanism to notify multiple objects about events that happen to the object they're observing

## Problem Solved

The Observer pattern addresses several common software design challenges:

1. **Tight Coupling**: When objects need to stay synchronized, hard-coding their relationships creates tight coupling
2. **Scalability**: Adding new dependent objects requires modifying existing code
3. **Broadcasting**: Need to notify multiple objects about state changes without knowing their concrete types
4. **Dynamic Subscriptions**: Objects should be able to subscribe and unsubscribe at runtime

## Structure

### Components

1. **Subject (Interface)**
   - Knows its observers and provides an interface for attaching and detaching observer objects
   - Defines methods: `registerObserver()`, `removeObserver()`, `notifyObservers()`

2. **Observer (Interface)**
   - Defines an updating interface for objects that should be notified of changes in a subject
   - Defines method: `update()`

3. **ConcreteSubject (WeatherData)**
   - Stores state of interest to ConcreteObserver objects
   - Sends notifications to its observers when its state changes
   - Manages the list of observers

4. **ConcreteObserver (CurrentConditionsDisplay, StatisticsDisplay, ForecastDisplay)**
   - Maintains a reference to a ConcreteSubject object
   - Implements the Observer updating interface to keep its state consistent with the subject's state

## Weather Station Example

This implementation demonstrates the Observer pattern using a weather monitoring system:

### Scenario
A weather station measures temperature, humidity, and barometric pressure. Multiple display devices need to show different aspects of this data:
- **Current Conditions Display**: Shows current temperature and humidity
- **Statistics Display**: Shows average, minimum, and maximum temperatures
- **Forecast Display**: Predicts weather based on pressure trends

### Key Features

1. **Automatic Updates**: When weather data changes, all registered displays automatically receive updates
2. **Loose Coupling**: Displays don't know about each other or the internal workings of WeatherData
3. **Dynamic Registration**: Displays can register or unregister at runtime
4. **Extensibility**: New display types can be added without modifying existing code

## Class Diagram

```
┌─────────────────┐
│    <<interface>>│
│     Subject     │
├─────────────────┤
│ +registerObserver(Observer)│
│ +removeObserver(Observer)  │
│ +notifyObservers()         │
└────────▲────────┘
         │
         │implements
         │
┌────────┴────────┐
│  WeatherData    │
├─────────────────┤
│ -observers: List│
│ -temperature    │
│ -humidity       │
│ -pressure       │
├─────────────────┤
│ +setMeasurements()│
│ +measurementsChanged()│
└─────────────────┘
         │
         │notifies
         ▼
┌─────────────────┐
│    <<interface>>│
│     Observer    │
├─────────────────┤
│ +update(temp, humidity, pressure)│
└────────▲────────┘
         │
         │implements
         ├──────────────┬──────────────┬──────────────┐
         │              │              │              │
┌────────┴────────┐ ┌──┴──────────┐ ┌─┴──────────────┐
│CurrentConditions│ │Statistics   │ │ForecastDisplay │
│Display          │ │Display      │ │                │
└─────────────────┘ └─────────────┘ └────────────────┘
```

## Implementation Details

### Subject Interface (Subject.java)
Defines the contract for managing observers:
- `registerObserver()`: Adds an observer to the notification list
- `removeObserver()`: Removes an observer from the notification list
- `notifyObservers()`: Alerts all registered observers of state changes

### Observer Interface (Observer.java)
Defines the contract for receiving updates:
- `update()`: Called by the subject when state changes, passing relevant data

### WeatherData (ConcreteSubject)
- Maintains weather measurements (temperature, humidity, pressure)
- Manages a list of registered observers
- Notifies all observers when measurements change via `setMeasurements()`

### Display Classes (ConcreteObservers)

**CurrentConditionsDisplay**:
- Shows current temperature and humidity
- Updates immediately when weather changes

**StatisticsDisplay**:
- Tracks temperature statistics over time
- Calculates and displays average, minimum, and maximum temperatures
- Maintains state across multiple updates

**ForecastDisplay**:
- Predicts weather based on barometric pressure trends
- Compares current pressure with previous reading
- Uses simple logic: rising pressure = improving weather, falling = worsening

## How It Works

1. **Initialization**:
   ```java
   WeatherData weatherData = new WeatherData();
   CurrentConditionsDisplay display = new CurrentConditionsDisplay(weatherData);
   ```
   - Subject is created
   - Observers are created and automatically register with the subject

2. **State Change**:
   ```java
   weatherData.setMeasurements(80.0f, 65.0f, 30.4f);
   ```
   - Weather data is updated
   - `notifyObservers()` is automatically called

3. **Notification**:
   - Subject iterates through all registered observers
   - Calls `update()` on each observer with new data

4. **Observer Update**:
   - Each observer receives the data
   - Updates its internal state
   - Displays the information in its specific format

5. **Dynamic Management**:
   ```java
   weatherData.removeObserver(display);  // Unsubscribe
   weatherData.registerObserver(display); // Re-subscribe
   ```

## Design Principles Applied

1. **Loose Coupling**: Subject and observers are loosely coupled through interfaces
2. **Open/Closed Principle**: Open for extension (new observer types) but closed for modification
3. **Dependency Inversion**: Both subject and observers depend on abstractions (interfaces)
4. **Single Responsibility**: Each observer has a single, well-defined responsibility

## Advantages

1. **Loose Coupling**: Subject and observers are loosely coupled, promoting flexibility
2. **Dynamic Relationships**: Observers can be added or removed at runtime
3. **Broadcast Communication**: Subject can notify multiple observers without knowing their concrete types
4. **Reusability**: Subjects and observers can be reused independently
5. **Extensibility**: New observer types can be added without modifying the subject

## Disadvantages

1. **Memory Leaks**: If observers aren't properly unregistered, they can cause memory leaks
2. **Unexpected Updates**: Observers may be notified in unpredictable order
3. **Performance**: Notifying many observers can impact performance
4. **Complexity**: Can make the code flow harder to follow for complex scenarios

## When to Use

Use the Observer pattern when:
- Changes to one object require changing others, and you don't know how many objects need to be changed
- An object should be able to notify other objects without making assumptions about who these objects are
- You need a subscription mechanism for event handling
- You want to achieve loose coupling between objects
- You're implementing event-driven systems or MVC architectures

## Real-World Applications

1. **GUI Event Handling**: Button clicks notifying multiple listeners
2. **Model-View-Controller (MVC)**: Model notifying views of data changes
3. **Event Management Systems**: Publishers broadcasting events to subscribers
4. **News Feeds**: Users subscribing to updates from content creators
5. **Stock Market Monitoring**: Multiple displays updating when stock prices change
6. **Social Media Notifications**: Followers notified when someone posts content

## Running the Demo

Compile and run the `ObserverDemo` class:

```bash
# Using Gradle
./gradlew run --args="com.designpatterns.behavioral.observer.ObserverDemo"

# Using Java directly
javac com/designpatterns/behavioral/observer/*.java
java com.designpatterns.behavioral.observer.ObserverDemo
```

### Expected Output

The demo demonstrates:
1. Multiple observers registering with a subject
2. Automatic notification when weather measurements change
3. Each observer displaying data in its specific format
4. Removing an observer and showing it no longer receives updates
5. Re-registering an observer to resume receiving updates

## Extensions and Variations

### Push vs. Pull Model

**Current Implementation (Push)**:
- Subject pushes all data to observers in `update()`
- Observers receive data whether they need it or not

**Alternative (Pull)**:
```java
public interface Observer {
    void update();  // No parameters
}

// In observer implementation:
public void update() {
    float temp = weatherData.getTemperature();  // Pull only needed data
    float humidity = weatherData.getHumidity();
    display();
}
```

### Generic Observer

Make the pattern more flexible with generics:
```java
public interface Observer<T> {
    void update(T data);
}

public interface Subject<T> {
    void registerObserver(Observer<T> observer);
    void removeObserver(Observer<T> observer);
    void notifyObservers(T data);
}
```

### Event Object Pattern

Pass a single event object instead of multiple parameters:
```java
public class WeatherEvent {
    private float temperature;
    private float humidity;
    private float pressure;
    // getters and constructor
}

public interface Observer {
    void update(WeatherEvent event);
}
```

## Related Patterns

- **Mediator**: Centralizes complex communications between related objects
- **Singleton**: Subject is often implemented as a singleton
- **Chain of Responsibility**: Can be used with Observer to pass events through a chain
- **Command**: Can encapsulate observer notifications as command objects

## Best Practices

1. **Avoid Memory Leaks**: Always unregister observers when they're no longer needed
2. **Thread Safety**: Consider synchronization if observers can be added/removed from multiple threads
3. **Notification Order**: Don't rely on the order of observer notifications
4. **Avoid Circular Dependencies**: Be careful of observers that modify the subject during update
5. **Error Handling**: Handle exceptions in observer updates to prevent one failing observer from affecting others

## Conclusion

The Observer pattern is a fundamental design pattern that enables loose coupling and efficient one-to-many communication. The weather station example demonstrates how multiple displays can independently react to weather data changes without tight coupling. This pattern is widely used in event-driven programming, GUI frameworks, and any scenario requiring broadcast communication between objects.
