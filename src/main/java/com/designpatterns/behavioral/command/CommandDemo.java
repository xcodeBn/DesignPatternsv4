package com.designpatterns.behavioral.command;

import java.util.Arrays;

/**
 * CommandDemo - Demonstrates the Command Pattern
 * Shows single commands, undo/redo functionality, and macro commands.
 *
 * @author Hassan Bazzoun
 */
public class CommandDemo {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("COMMAND PATTERN - Smart Home Demo");
        System.out.println("========================================");

        // Create receivers
        Light livingRoomLight = new Light("Living Room");
        Light bedroomLight = new Light("Bedroom");
        Thermostat homeThermostat = new Thermostat("Home");

        // Create invoker
        RemoteControl remote = new RemoteControl();

        // ===== Demo 1: Single Commands =====
        System.out.println("\n===== Demo 1: Single Commands =====");

        Command livingRoomOn = new LightOnCommand(livingRoomLight);
        Command bedroomOn = new LightOnCommand(bedroomLight);
        Command setTemp22 = new SetTemperatureCommand(homeThermostat, 22);

        remote.executeCommand(livingRoomOn);
        remote.executeCommand(bedroomOn);
        remote.executeCommand(setTemp22);

        // ===== Demo 2: Undo Functionality =====
        System.out.println("\n\n===== Demo 2: Undo Functionality =====");

        remote.showHistory();

        remote.undo(); // Undo temperature change
        remote.undo(); // Undo bedroom light
        remote.undo(); // Undo living room light

        // ===== Demo 3: Redo Functionality =====
        System.out.println("\n\n===== Demo 3: Redo Functionality =====");

        remote.redo(); // Redo living room light
        remote.redo(); // Redo bedroom light

        // ===== Demo 4: More Commands =====
        System.out.println("\n\n===== Demo 4: More Commands =====");

        Command livingRoomOff = new LightOffCommand(livingRoomLight);
        Command setTemp18 = new SetTemperatureCommand(homeThermostat, 18);

        remote.executeCommand(livingRoomOff);
        remote.executeCommand(setTemp18);

        remote.showHistory();

        // ===== Demo 5: Macro Commands =====
        System.out.println("\n\n===== Demo 5: Macro Commands =====");
        System.out.println("Creating 'Good Night' macro...");

        // Good Night macro: turn off all lights and lower temperature
        Command bedroomOff = new LightOffCommand(bedroomLight);
        Command setTemp16 = new SetTemperatureCommand(homeThermostat, 19);

        remote.executeMacro(Arrays.asList(
            livingRoomOff,
            bedroomOff,
            setTemp16
        ));

        // ===== Demo 6: Undo Macro Command =====
        System.out.println("\n\n===== Demo 6: Undo Macro Command =====");
        System.out.println("Undoing 'Good Night' macro...");

        remote.undo(); // This will undo the entire macro

        // ===== Demo 7: Another Macro =====
        System.out.println("\n\n===== Demo 7: 'Wake Up' Macro =====");

        // Wake Up macro: turn on bedroom light and increase temperature
        Command bedroomOnAgain = new LightOnCommand(bedroomLight);
        Command setTemp23 = new SetTemperatureCommand(homeThermostat, 23);

        remote.executeMacro(Arrays.asList(
            bedroomOnAgain,
            setTemp23
        ));

        // ===== Demo 8: Final History =====
        System.out.println("\n\n===== Demo 8: Final Command History =====");
        remote.showHistory();

        // ===== Demo 9: Multiple Undos =====
        System.out.println("\n\n===== Demo 9: Multiple Undos =====");
        remote.undo();
        remote.undo();
        remote.undo();

        // ===== Summary =====
        System.out.println("\n========================================");
        System.out.println("DEMO COMPLETE");
        System.out.println("========================================");
        System.out.println("\nKey Features Demonstrated:");
        System.out.println("1. Command encapsulation");
        System.out.println("2. Undo functionality");
        System.out.println("3. Redo functionality");
        System.out.println("4. Macro commands (multiple commands at once)");
        System.out.println("5. Command history tracking");
        System.out.println("6. Multiple receivers (Light, Thermostat)");
        System.out.println("========================================");
    }
}
