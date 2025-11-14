package com.designpatterns.creational.abstractfactory;

/**
 * Concrete Factory - Creates Mac-styled UI components
 *
 * @author Hassan Bazzoun
 */
public class MacFactory implements UIFactory {
    @Override
    public Button createButton() {
        return new MacButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new MacCheckbox();
    }
}
