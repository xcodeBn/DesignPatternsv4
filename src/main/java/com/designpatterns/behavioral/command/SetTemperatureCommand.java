package com.designpatterns.behavioral.command;

/**
 * SetTemperatureCommand - Concrete Command
 * Sets thermostat to a specific temperature and remembers previous state.
 *
 * @author Hassan Bazzoun
 */
public class SetTemperatureCommand implements Command {
    private Thermostat thermostat;
    private int newTemperature;
    private int previousTemperature;

    public SetTemperatureCommand(Thermostat thermostat, int temperature) {
        this.thermostat = thermostat;
        this.newTemperature = temperature;
    }

    @Override
    public void execute() {
        previousTemperature = thermostat.getTemperature();
        thermostat.setTemperature(newTemperature);
    }

    @Override
    public void undo() {
        thermostat.setTemperature(previousTemperature);
    }

    @Override
    public String getDescription() {
        return "Set " + thermostat.getLocation() + " thermostat to " + newTemperature + "°C";
    }
}
