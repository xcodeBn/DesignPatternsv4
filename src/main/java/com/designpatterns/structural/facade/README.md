# Facade Design Pattern

## Overview
The **Facade Pattern** is a structural design pattern that provides a simplified interface to a complex subsystem. It defines a higher-level interface that makes the subsystem easier to use by hiding its complexity from clients.

**Author:** Hassan Bazzoun

## Intent
- Provide a unified interface to a set of interfaces in a subsystem
- Make a complex subsystem easier to use
- Reduce dependencies between clients and subsystem components
- Create a single entry point to a complex system

## Problem
When working with complex libraries, frameworks, or subsystems:
- Clients need to interact with many different classes
- Understanding all the interfaces and their relationships is difficult
- Code becomes tightly coupled to subsystem implementation details
- Simple tasks require multiple steps across different components
- Making changes to the subsystem can break client code

## Solution
The Facade pattern solves these problems by:
1. Creating a single class that provides simple methods for common tasks
2. Delegating client requests to appropriate subsystem objects
3. Hiding the complexity of subsystem interactions
4. Providing a cleaner, more intuitive interface

## Structure

```
┌─────────────┐
│   Client    │
└──────┬──────┘
       │
       │ uses
       ▼
┌─────────────────────┐
│      Facade         │
│  ┌───────────────┐  │
│  │ +operation1() │  │
│  │ +operation2() │  │
│  └───────────────┘  │
└──┬──────┬──────┬───┘
   │      │      │
   │      │      │ delegates to
   ▼      ▼      ▼
┌────┐ ┌────┐ ┌────┐
│ S1 │ │ S2 │ │ S3 │  Subsystem Classes
└────┘ └────┘ └────┘
```

## Implementation: Home Theater Example

### Subsystem Components

#### 1. DVDPlayer.java
Handles DVD playback operations:
- Power on/off
- Insert/eject DVD
- Play/pause/stop functionality

#### 2. Projector.java
Manages video projection:
- Power control
- Input selection
- Screen mode (widescreen/normal)
- Focus adjustment

#### 3. SoundSystem.java
Controls audio settings:
- Power management
- Volume control
- Audio modes (surround sound/stereo)
- Input source selection

#### 4. Lights.java
Controls theater lighting:
- On/off functionality
- Dimming capabilities
- Brightness level management

### Facade

#### 5. HomeTheaterFacade.java
Provides simplified methods:
```java
public void watchMovie(String movie)
public void endMovie()
public void pauseMovie()
public void resumeMovie()
public void adjustVolume(int level)
```

Each method internally orchestrates multiple subsystem calls in the correct sequence.

## Example Usage

### Without Facade (Complex)
```java
// Client needs to know about all subsystems
lights.dim(10);
projector.on();
projector.setInput(dvdPlayer);
projector.wideScreenMode();
projector.focus();
soundSystem.on();
soundSystem.setDVDAudio();
soundSystem.setSurroundSound();
soundSystem.setVolume(8);
dvdPlayer.on();
dvdPlayer.insertDVD("The Matrix");
dvdPlayer.play();
```

### With Facade (Simple)
```java
// Client uses simple facade interface
HomeTheaterFacade homeTheater = new HomeTheaterFacade(
    dvdPlayer, projector, soundSystem, lights
);

homeTheater.watchMovie("The Matrix");  // One simple call!
```

## Key Benefits

### 1. **Simplicity**
- Reduces complexity for client code
- Provides easy-to-use methods for common operations
- Hides subsystem implementation details

### 2. **Loose Coupling**
- Clients depend on the facade, not on subsystem classes
- Easier to modify subsystem without affecting clients
- Promotes separation of concerns

### 3. **Ease of Use**
- Single point of interaction
- Intuitive interface for common tasks
- Reduced learning curve for using the subsystem

### 4. **Flexibility**
- Clients can still access subsystem classes directly if needed
- Facade is optional, not restrictive
- Can create multiple facades for different use cases

### 5. **Maintainability**
- Changes to subsystem are localized to the facade
- Easier to refactor subsystem implementation
- Clear responsibility boundaries

## When to Use

Use the Facade pattern when:

1. **Complex Subsystem**: You have a complex subsystem with many interdependent classes
2. **Simplification Needed**: You want to provide a simple interface for common operations
3. **Layering**: You want to layer your subsystem into distinct levels
4. **Decoupling**: You want to reduce dependencies between clients and subsystems
5. **Multiple Entry Points**: The subsystem has multiple interfaces with many dependencies

## Real-World Examples

1. **Computer Startup**
   - Facade: Power button
   - Subsystems: CPU, memory, hard drive, graphics card, etc.

2. **Restaurant**
   - Facade: Waiter
   - Subsystems: Kitchen, bar, cashier, inventory

3. **Java Libraries**
   - `javax.faces.context.FacesContext` uses Facade pattern
   - `java.net.URL` provides simplified access to complex networking

4. **Frameworks**
   - Spring Framework's template classes (JdbcTemplate, RestTemplate)
   - Hibernate's SessionFactory

## Comparison with Other Patterns

### Adapter vs Facade
- **Adapter**: Converts one interface to another for compatibility
- **Facade**: Simplifies a complex interface

### Facade vs Mediator
- **Facade**: Unidirectional, simplifies subsystem access
- **Mediator**: Bidirectional, manages communication between colleagues

### Facade vs Abstract Factory
- **Facade**: Simplifies existing subsystem
- **Abstract Factory**: Creates families of related objects

## Class Diagram

```
┌──────────────────────────┐
│   FacadeDemo (Client)    │
└────────────┬─────────────┘
             │
             │ uses
             ▼
┌──────────────────────────┐
│  HomeTheaterFacade       │
├──────────────────────────┤
│ - dvdPlayer              │
│ - projector              │
│ - soundSystem            │
│ - lights                 │
├──────────────────────────┤
│ + watchMovie(String)     │
│ + endMovie()             │
│ + pauseMovie()           │
│ + resumeMovie()          │
│ + adjustVolume(int)      │
└─┬────┬─────┬─────┬──────┘
  │    │     │     │
  │    │     │     │ delegates to
  │    │     │     │
  ▼    ▼     ▼     ▼
┌────────┐ ┌──────────┐ ┌─────────────┐ ┌────────┐
│DVDPlayer│ │Projector │ │SoundSystem  │ │Lights  │
├────────┤ ├──────────┤ ├─────────────┤ ├────────┤
│+on()   │ │+on()     │ │+on()        │ │+on()   │
│+off()  │ │+off()    │ │+off()       │ │+off()  │
│+play() │ │+focus()  │ │+setVolume() │ │+dim()  │
│+stop() │ │+wideScreen│ │+setSurround│ │        │
└────────┘ └──────────┘ └─────────────┘ └────────┘
```

## Running the Demo

```bash
# Navigate to project directory
cd /home/user/DesignPatterns

# Compile
javac src/main/java/com/designpatterns/structural/facade/*.java

# Run
java -cp src/main/java com.designpatterns.structural.facade.FacadeDemo
```

Or using Gradle:
```bash
./gradlew run -PmainClass=com.designpatterns.structural.facade.FacadeDemo
```

## Expected Output

The demo shows two scenarios:
1. **Without Facade**: Manual control of each subsystem with many steps
2. **With Facade**: Simple one-line operations that hide complexity

You'll see the difference in code complexity and ease of use.

## Best Practices

1. **Keep It Simple**: The facade should simplify, not complicate
2. **Don't Hide Everything**: Allow direct subsystem access when needed
3. **Single Responsibility**: Each facade method should have one clear purpose
4. **Document Well**: Explain what the facade does internally
5. **Consider Multiple Facades**: Different clients may need different simplified interfaces

## Potential Drawbacks

1. **God Object Risk**: Facade can become too large and complex
2. **Limited Flexibility**: May not expose all subsystem capabilities
3. **Additional Layer**: Adds one more layer of indirection
4. **Maintenance**: Must update facade when subsystem changes significantly

## Conclusion

The Facade pattern is a powerful tool for managing complexity in software systems. By providing a simplified interface to complex subsystems, it makes code easier to use, understand, and maintain. The Home Theater example demonstrates how a facade can transform a complex multi-step process into simple, intuitive method calls.

## References

- "Design Patterns: Elements of Reusable Object-Oriented Software" by Gang of Four
- "Head First Design Patterns" by Freeman & Freeman
- Oracle Java Documentation on Design Patterns
