package com.designpatterns.creational.abstractfactory;

/**
 * Concrete product - Mac-styled Checkbox
 *
 * @author Hassan Bazzoun
 */
public class MacCheckbox implements Checkbox {
    private boolean checked = false;

    @Override
    public void render() {
        System.out.println(checked ? "◉ Mac Checkbox" : "○ Mac Checkbox");
    }

    @Override
    public void toggle() {
        checked = !checked;
        System.out.println("Mac checkbox toggled to: " + (checked ? "checked" : "unchecked"));
    }
}
