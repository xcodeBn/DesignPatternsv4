# Command Design Pattern

## Overview
The Command pattern is a behavioral design pattern that encapsulates a request as an object, thereby allowing you to parameterize clients with different requests, queue or log requests, and support undoable operations.

**Author:** Hassan Bazzoun

## Pattern Type
Behavioral Design Pattern

## Intent
- Encapsulate a request as an object
- Decouple sender (invoker) from receiver
- Support undo/redo operations
- Queue and log operations
- Support macro commands (composite commands)

## Components

### 1. Command Interface (`Command.java`)
- Declares the interface for executing operations
- Includes `execute()` method for performing the action
- Includes `undo()` method for reversing the action
- Includes `getDescription()` for command documentation

### 2. Concrete Commands
- **`LightOnCommand.java`**: Turns a light on and remembers previous brightness
- **`LightOffCommand.java`**: Turns a light off and remembers previous state
- **`SetTemperatureCommand.java`**: Sets thermostat temperature and remembers previous value

### 3. Receivers
- **`Light.java`**: Smart light that can be turned on/off and dimmed
- **`Thermostat.java`**: Smart thermostat that controls temperature

### 4. Invoker (`RemoteControl.java`)
- Stores commands and executes them
- Maintains command history using Stack
- Provides undo/redo functionality
- Supports macro commands (multiple commands executed together)
- Tracks command history

### 5. Demo (`CommandDemo.java`)
- Demonstrates all features of the pattern
- Shows single command execution
- Demonstrates undo/redo functionality
- Shows macro command execution
- Displays command history

## Class Diagram

```
┌─────────────┐
│   Command   │ (Interface)
├─────────────┤
│ + execute() │
│ + undo()    │
│ + getDesc() │
└──────┬──────┘
       │
       ├──────────────────┬──────────────────┬──────────────────┐
       │                  │                  │                  │
┌──────▼────────┐  ┌──────▼────────┐  ┌──────▼────────────┐  ┌──────▼────────┐
│ LightOnCommand│  │LightOffCommand│  │SetTemperature    │  │ MacroCommand  │
├───────────────┤  ├───────────────┤  │Command           │  ├───────────────┤
│ - light       │  │ - light       │  ├──────────────────┤  │ - commands[]  │
│ - prevBright  │  │ - prevBright  │  │ - thermostat     │  ├───────────────┤
├───────────────┤  ├───────────────┤  │ - newTemp        │  │ + execute()   │
│ + execute()   │  │ + execute()   │  │ - prevTemp       │  │ + undo()      │
│ + undo()      │  │ + undo()      │  ├──────────────────┤  └───────────────┘
└───────┬───────┘  └───────┬───────┘  │ + execute()      │
        │                  │          │ + undo()         │
        │                  │          └────────┬─────────┘
        │                  │                   │
        ▼                  ▼                   ▼
   ┌────────┐         ┌────────┐         ┌────────────┐
   │ Light  │         │ Light  │         │ Thermostat │
   ├────────┤         ├────────┤         ├────────────┤
   │ + on() │         │ + off()│         │ + setTemp()│
   │ + off()│         │ + dim()│         │ + getTemp()│
   │ + dim()│         └────────┘         └────────────┘
   └────────┘

┌─────────────────┐
│ RemoteControl   │ (Invoker)
├─────────────────┤
│ - cmdHistory    │
│ - redoStack     │
├─────────────────┤
│ + executeCmd()  │
│ + undo()        │
│ + redo()        │
│ + executeMacro()│
│ + showHistory() │
└─────────────────┘
```

## Key Features

### 1. Command Encapsulation
Each command encapsulates:
- The action to perform
- The receiver object
- The parameters needed
- The previous state for undo

### 2. Undo/Redo Functionality
- Commands store their previous state
- `undo()` restores the previous state
- Redo stack maintains undone commands
- Works with both single and macro commands

### 3. Macro Commands
- Combine multiple commands into one
- Execute all commands in sequence
- Undo all commands in reverse order
- Perfect for "scenes" or "routines"

### 4. Command History
- Stack-based history tracking
- View all executed commands
- Clear history functionality
- Supports unlimited undo levels

## Smart Home Example

This implementation demonstrates a smart home control system:

### Devices (Receivers)
1. **Smart Lights**
   - Turn on/off
   - Adjustable brightness (0-100%)
   - Multiple locations (Living Room, Bedroom, etc.)

2. **Smart Thermostat**
   - Set specific temperature (16-30°C)
   - Remembers previous temperature for undo
   - Location-based

### Commands
1. **LightOnCommand**: Turns light to full brightness
2. **LightOffCommand**: Turns light completely off
3. **SetTemperatureCommand**: Sets thermostat to specific temperature

### Macro Examples
1. **"Good Night" Macro**
   - Turn off all lights
   - Lower temperature
   - All undoable as a single operation

2. **"Wake Up" Macro**
   - Turn on bedroom light
   - Increase temperature
   - Prepare the home for the day

## Usage Example

```java
// Create receivers
Light livingRoomLight = new Light("Living Room");
Thermostat thermostat = new Thermostat("Home");

// Create invoker
RemoteControl remote = new RemoteControl();

// Create and execute commands
Command lightOn = new LightOnCommand(livingRoomLight);
Command setTemp = new SetTemperatureCommand(thermostat, 22);

remote.executeCommand(lightOn);
remote.executeCommand(setTemp);

// Undo last command
remote.undo();

// Redo undone command
remote.redo();

// Execute macro command
remote.executeMacro(Arrays.asList(
    new LightOffCommand(livingRoomLight),
    new SetTemperatureCommand(thermostat, 18)
));

// View command history
remote.showHistory();
```

## When to Use

### Use the Command Pattern when:
1. You need to parameterize objects with operations
2. You need to queue operations
3. You need to support undo/redo
4. You need to log operations
5. You want to structure a system around high-level operations
6. You need to support macro commands or transactions

### Don't use when:
1. The system is simple and doesn't need undo/redo
2. Commands don't need to be queued or logged
3. The overhead of creating command objects is too high
4. Direct method calls are sufficient

## Advantages

1. **Decoupling**: Separates the object that invokes the operation from the one that performs it
2. **Extensibility**: Easy to add new commands without changing existing code
3. **Undo/Redo**: Built-in support for reversible operations
4. **Macro Commands**: Combine multiple commands into composite operations
5. **Queueing**: Commands can be queued and executed later
6. **Logging**: Command history provides an audit trail
7. **Transaction Support**: Group commands and execute/undo as a unit

## Disadvantages

1. **Complexity**: Increases the number of classes in the system
2. **Overhead**: Each command requires a separate class
3. **Memory**: Storing command history consumes memory
4. **State Management**: Commands must properly manage state for undo

## Real-World Applications

1. **GUI Frameworks**: Menu items, buttons, keyboard shortcuts
2. **Text Editors**: Undo/redo functionality
3. **Database Transactions**: Commit/rollback operations
4. **Smart Home Systems**: Device automation and scenes
5. **Game Development**: Player action replay, turn-based games
6. **Workflow Systems**: Task scheduling and execution
7. **Remote Controls**: TV remotes, universal remotes

## Related Patterns

1. **Composite**: Macro commands use the Composite pattern
2. **Memento**: Can be used to store command state
3. **Prototype**: Commands can be cloned for reuse
4. **Chain of Responsibility**: Commands can be chained
5. **Strategy**: Commands encapsulate algorithms like Strategy

## Running the Demo

```bash
# Compile
javac com/designpatterns/behavioral/command/*.java

# Run
java com.designpatterns.behavioral.command.CommandDemo
```

## Expected Output

The demo will show:
1. Single command execution
2. Undo operations
3. Redo operations
4. Macro command execution
5. Undoing macro commands
6. Command history display
7. Multiple device control

## Conclusion

The Command pattern is essential for building flexible, maintainable systems that need to support undoable operations, command queuing, or macro functionality. This Smart Home example demonstrates how the pattern can elegantly handle complex interactions between multiple devices while maintaining clean separation of concerns.
