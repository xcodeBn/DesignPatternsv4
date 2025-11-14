package com.designpatterns.behavioral.command;

/**
 * Command Interface
 * Declares methods for executing and undoing commands.
 *
 * @author Hassan Bazzoun
 */
public interface Command {
    /**
     * Executes the command
     */
    void execute();

    /**
     * Undoes the command
     */
    void undo();

    /**
     * Returns a description of the command
     *
     * @return String description of the command
     */
    String getDescription();
}
