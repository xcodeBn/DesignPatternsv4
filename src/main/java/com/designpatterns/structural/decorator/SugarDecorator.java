package com.designpatterns.structural.decorator;

/**
 * Concrete Decorator that adds sugar to the coffee.
 *
 * This decorator enhances a Coffee object by adding sugar, demonstrating
 * the flexibility of the Decorator pattern in adding features incrementally.
 * Multiple sugar decorators can be applied to the same coffee to add
 * multiple servings of sugar.
 *
 * @author Hassan Bazzoun
 */
public class SugarDecorator extends CoffeeDecorator {

    /**
     * Constructs a SugarDecorator that wraps the given coffee object.
     *
     * @param coffee The coffee object to which sugar will be added
     */
    public SugarDecorator(Coffee coffee) {
        super(coffee);
    }

    /**
     * Returns the description with sugar added.
     * Calls the wrapped coffee's getDescription() and appends ", Sugar".
     *
     * @return The enhanced description including sugar
     */
    @Override
    public String getDescription() {
        return decoratedCoffee.getDescription() + ", Sugar";
    }

    /**
     * Returns the total cost including the sugar addition.
     * Calls the wrapped coffee's getCost() and adds $0.20 for sugar.
     *
     * @return The total cost with sugar added
     */
    @Override
    public double getCost() {
        return decoratedCoffee.getCost() + 0.20;
    }
}
