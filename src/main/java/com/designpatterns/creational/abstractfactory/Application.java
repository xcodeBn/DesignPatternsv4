package com.designpatterns.creational.abstractfactory;

/**
 * Application class that uses the UI Factory
 * Notice: It doesn't know which specific factory it's using!
 *
 * @author Hassan Bazzoun
 */
public class Application {
    private Button button;
    private Checkbox checkbox;

    public Application(UIFactory factory) {
        this.button = factory.createButton();
        this.checkbox = factory.createCheckbox();
    }

    public void render() {
        System.out.println("\nRendering Application UI:");
        System.out.println("=".repeat(40));
        button.render();
        checkbox.render();
        System.out.println("=".repeat(40));
    }

    public void interact() {
        System.out.println("\nUser Interactions:");
        System.out.println("-".repeat(40));
        button.onClick();
        checkbox.toggle();
        checkbox.render();
        System.out.println("-".repeat(40));
    }
}
