package com.designpatterns.behavioral.command;

/**
 * LightOnCommand - Concrete Command
 * Turns on a light and remembers the previous state for undo.
 *
 * @author Hassan Bazzoun
 */
public class LightOnCommand implements Command {
    private Light light;
    private int previousBrightness;

    public LightOnCommand(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        previousBrightness = light.getBrightness();
        light.on();
    }

    @Override
    public void undo() {
        if (previousBrightness > 0) {
            light.dim(previousBrightness);
        } else {
            light.off();
        }
    }

    @Override
    public String getDescription() {
        return "Turn ON " + light.getLocation() + " light";
    }
}
