package com.designpatterns.behavioral.command;

/**
 * LightOffCommand - Concrete Command
 * Turns off a light and remembers the previous brightness for undo.
 *
 * @author Hassan Bazzoun
 */
public class LightOffCommand implements Command {
    private Light light;
    private int previousBrightness;

    public LightOffCommand(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        previousBrightness = light.getBrightness();
        light.off();
    }

    @Override
    public void undo() {
        if (previousBrightness > 0) {
            light.dim(previousBrightness);
        }
    }

    @Override
    public String getDescription() {
        return "Turn OFF " + light.getLocation() + " light";
    }
}
