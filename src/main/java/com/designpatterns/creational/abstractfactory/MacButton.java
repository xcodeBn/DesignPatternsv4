package com.designpatterns.creational.abstractfactory;

/**
 * Concrete product - Mac-styled Button
 *
 * @author Hassan Bazzoun
 */
public class MacButton implements Button {
    @Override
    public void render() {
        System.out.println("╭─────────────╮");
        System.out.println("│  Mac Button │");
        System.out.println("╰─────────────╯");
    }

    @Override
    public void onClick() {
        System.out.println("Mac button clicked - Opening macOS dialog");
    }
}
