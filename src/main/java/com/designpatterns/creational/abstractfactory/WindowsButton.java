package com.designpatterns.creational.abstractfactory;

/**
 * Concrete product - Windows-styled Button
 *
 * @author Hassan Bazzoun
 */
public class WindowsButton implements Button {
    @Override
    public void render() {
        System.out.println("┌─────────────────┐");
        System.out.println("│  Windows Button │");
        System.out.println("└─────────────────┘");
    }

    @Override
    public void onClick() {
        System.out.println("Windows button clicked - Opening Windows dialog");
    }
}
