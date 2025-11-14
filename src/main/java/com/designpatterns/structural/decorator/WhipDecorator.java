package com.designpatterns.structural.decorator;

/**
 * Concrete Decorator that adds whipped cream to the coffee.
 *
 * This decorator adds a premium topping to the coffee, demonstrating how
 * different decorators can add different features with different costs.
 * Whipped cream is more expensive than basic additions like sugar,
 * showing the flexibility of the pricing model in the Decorator pattern.
 *
 * @author Hassan Bazzoun
 */
public class WhipDecorator extends CoffeeDecorator {

    /**
     * Constructs a WhipDecorator that wraps the given coffee object.
     *
     * @param coffee The coffee object to which whipped cream will be added
     */
    public WhipDecorator(Coffee coffee) {
        super(coffee);
    }

    /**
     * Returns the description with whipped cream added.
     * Calls the wrapped coffee's getDescription() and appends ", Whipped Cream".
     *
     * @return The enhanced description including whipped cream
     */
    @Override
    public String getDescription() {
        return decoratedCoffee.getDescription() + ", Whipped Cream";
    }

    /**
     * Returns the total cost including the whipped cream addition.
     * Calls the wrapped coffee's getCost() and adds $0.70 for whipped cream.
     *
     * @return The total cost with whipped cream added
     */
    @Override
    public double getCost() {
        return decoratedCoffee.getCost() + 0.70;
    }
}
