package com.designpatterns.structural.decorator;

/**
 * Base Decorator class that implements the Coffee interface and maintains
 * a reference to a Coffee object.
 *
 * This abstract class serves as the foundation for all concrete decorators.
 * It implements the Coffee interface and wraps another Coffee object,
 * delegating calls to the wrapped object while allowing subclasses to
 * add additional behavior before or after delegation.
 *
 * This is a key component of the Decorator pattern - it allows decorators
 * to be stacked on top of each other and on top of the base component.
 *
 * @author Hassan Bazzoun
 */
public abstract class CoffeeDecorator implements Coffee {

    /**
     * The wrapped coffee object. This could be a SimpleCoffee or another
     * decorator, allowing for flexible composition of features.
     */
    protected Coffee decoratedCoffee;

    /**
     * Constructs a decorator that wraps the given coffee object.
     *
     * @param coffee The coffee object to be decorated
     */
    public CoffeeDecorator(Coffee coffee) {
        this.decoratedCoffee = coffee;
    }

    /**
     * Delegates the getDescription call to the wrapped coffee object.
     * Concrete decorators will override this to add their own description.
     *
     * @return The description from the wrapped coffee
     */
    @Override
    public String getDescription() {
        return decoratedCoffee.getDescription();
    }

    /**
     * Delegates the getCost call to the wrapped coffee object.
     * Concrete decorators will override this to add their own cost.
     *
     * @return The cost from the wrapped coffee
     */
    @Override
    public double getCost() {
        return decoratedCoffee.getCost();
    }
}
