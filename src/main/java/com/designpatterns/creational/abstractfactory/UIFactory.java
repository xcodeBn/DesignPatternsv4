package com.designpatterns.creational.abstractfactory;

/**
 * Abstract Factory interface
 * Declares methods for creating abstract products (Button, Checkbox)
 *
 * @author Hassan Bazzoun
 */
public interface UIFactory {
    Button createButton();
    Checkbox createCheckbox();
}
