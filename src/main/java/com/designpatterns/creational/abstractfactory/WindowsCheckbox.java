package com.designpatterns.creational.abstractfactory;

/**
 * Concrete product - Windows-styled Checkbox
 *
 * @author Hassan Bazzoun
 */
public class WindowsCheckbox implements Checkbox {
    private boolean checked = false;

    @Override
    public void render() {
        System.out.println(checked ? "[✓] Windows Checkbox" : "[ ] Windows Checkbox");
    }

    @Override
    public void toggle() {
        checked = !checked;
        System.out.println("Windows checkbox toggled to: " + (checked ? "checked" : "unchecked"));
    }
}
