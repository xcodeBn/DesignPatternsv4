package com.designpatterns.structural.decorator;

/**
 * Concrete Decorator that adds milk to the coffee.
 *
 * This decorator wraps a Coffee object and adds milk functionality to it,
 * enhancing both the description and the cost. It demonstrates how the
 * Decorator pattern allows you to add responsibilities to objects dynamically
 * without modifying their structure.
 *
 * @author Hassan Bazzoun
 */
public class MilkDecorator extends CoffeeDecorator {

    /**
     * Constructs a MilkDecorator that wraps the given coffee object.
     *
     * @param coffee The coffee object to which milk will be added
     */
    public MilkDecorator(Coffee coffee) {
        super(coffee);
    }

    /**
     * Returns the description with milk added.
     * Calls the wrapped coffee's getDescription() and appends ", Milk".
     *
     * @return The enhanced description including milk
     */
    @Override
    public String getDescription() {
        return decoratedCoffee.getDescription() + ", Milk";
    }

    /**
     * Returns the total cost including the milk addition.
     * Calls the wrapped coffee's getCost() and adds $0.50 for milk.
     *
     * @return The total cost with milk added
     */
    @Override
    public double getCost() {
        return decoratedCoffee.getCost() + 0.50;
    }
}
