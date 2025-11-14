package com.designpatterns.creational.abstractfactory;

/**
 * Concrete Factory - Creates Windows-styled UI components
 *
 * @author Hassan Bazzoun
 */
public class WindowsFactory implements UIFactory {
    @Override
    public Button createButton() {
        return new WindowsButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new WindowsCheckbox();
    }
}
