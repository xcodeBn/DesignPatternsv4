package com.designpatterns.behavioral.command;

import java.util.Stack;
import java.util.ArrayList;
import java.util.List;

/**
 * RemoteControl - Invoker Class
 * Controls command execution with undo/redo functionality.
 * Supports single commands and macro commands.
 *
 * @author Hassan Bazzoun
 */
public class RemoteControl {
    private Stack<Command> commandHistory;
    private Stack<Command> redoStack;

    public RemoteControl() {
        this.commandHistory = new Stack<>();
        this.redoStack = new Stack<>();
    }

    /**
     * Executes a command and adds it to history
     *
     * @param command The command to execute
     */
    public void executeCommand(Command command) {
        System.out.println("\nExecuting: " + command.getDescription());
        command.execute();
        commandHistory.push(command);
        redoStack.clear(); // Clear redo stack when new command is executed
    }

    /**
     * Undoes the last executed command
     */
    public void undo() {
        if (!commandHistory.isEmpty()) {
            Command command = commandHistory.pop();
            System.out.println("\nUndoing: " + command.getDescription());
            command.undo();
            redoStack.push(command);
        } else {
            System.out.println("\nNothing to undo!");
        }
    }

    /**
     * Redoes the last undone command
     */
    public void redo() {
        if (!redoStack.isEmpty()) {
            Command command = redoStack.pop();
            System.out.println("\nRedoing: " + command.getDescription());
            command.execute();
            commandHistory.push(command);
        } else {
            System.out.println("\nNothing to redo!");
        }
    }

    /**
     * Executes a macro command (multiple commands at once)
     *
     * @param commands List of commands to execute
     */
    public void executeMacro(List<Command> commands) {
        System.out.println("\n========================================");
        System.out.println("Executing Macro Command:");
        System.out.println("========================================");

        MacroCommand macro = new MacroCommand(commands);
        executeCommand(macro);
    }

    /**
     * Shows the command history
     */
    public void showHistory() {
        System.out.println("\n========================================");
        System.out.println("Command History:");
        System.out.println("========================================");

        if (commandHistory.isEmpty()) {
            System.out.println("No commands in history");
        } else {
            int index = 1;
            for (Command cmd : commandHistory) {
                System.out.println(index++ + ". " + cmd.getDescription());
            }
        }
    }

    /**
     * Clears all command history
     */
    public void clearHistory() {
        commandHistory.clear();
        redoStack.clear();
        System.out.println("\nCommand history cleared");
    }

    /**
     * MacroCommand - Inner class for executing multiple commands
     */
    private class MacroCommand implements Command {
        private List<Command> commands;

        public MacroCommand(List<Command> commands) {
            this.commands = new ArrayList<>(commands);
        }

        @Override
        public void execute() {
            for (Command command : commands) {
                command.execute();
            }
        }

        @Override
        public void undo() {
            // Undo commands in reverse order
            for (int i = commands.size() - 1; i >= 0; i--) {
                commands.get(i).undo();
            }
        }

        @Override
        public String getDescription() {
            StringBuilder sb = new StringBuilder("Macro Command [");
            for (int i = 0; i < commands.size(); i++) {
                sb.append(commands.get(i).getDescription());
                if (i < commands.size() - 1) {
                    sb.append(", ");
                }
            }
            sb.append("]");
            return sb.toString();
        }
    }
}
