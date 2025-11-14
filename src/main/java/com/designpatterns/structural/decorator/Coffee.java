package com.designpatterns.structural.decorator;

/**
 * Component interface that defines the contract for all coffee types.
 * This is the base component in the Decorator pattern that all concrete
 * components and decorators will implement.
 *
 * In the Decorator pattern, this interface allows decorators to be treated
 * the same way as the concrete components they wrap.
 *
 * @author Hassan Bazzoun
 */
public interface Coffee {

    /**
     * Gets the description of the coffee and any added ingredients.
     *
     * @return A string describing the coffee
     */
    String getDescription();

    /**
     * Calculates the total cost of the coffee with all decorations.
     *
     * @return The total cost as a double value
     */
    double getCost();
}
