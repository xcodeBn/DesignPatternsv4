package com.designpatterns.structural.decorator;

/**
 * Concrete Component that represents a basic coffee without any additions.
 * This is the core object to which decorators can be added.
 *
 * In a real coffee shop, this would be a plain black coffee - the base
 * upon which customers can add various customizations like milk, sugar, etc.
 *
 * @author Hassan Bazzoun
 */
public class SimpleCoffee implements Coffee {

    /**
     * Returns the description of a simple coffee.
     *
     * @return Description of the basic coffee
     */
    @Override
    public String getDescription() {
        return "Simple Coffee";
    }

    /**
     * Returns the base cost of a simple coffee.
     *
     * @return The cost of a basic coffee ($2.00)
     */
    @Override
    public double getCost() {
        return 2.00;
    }
}
