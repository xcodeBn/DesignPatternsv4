package com.designpatterns.creational.prototype;

/**
 * Concrete implementation of Shape - Circle
 * Can be cloned to create new circles without expensive initialization.
 *
 * @author Hassan Bazzoun
 */
public class Circle extends Shape {
    private int radius;

    public Circle() {
        this.type = "Circle";
        this.color = "Red";
        this.radius = 10;
    }

    @Override
    public void draw() {
        System.out.println("╭" + "─".repeat(radius * 2) + "╮");
        for (int i = 0; i < radius; i++) {
            System.out.println("│" + " ".repeat(radius * 2) + "│");
        }
        System.out.println("╰" + "─".repeat(radius * 2) + "╯");
        System.out.println(this);
    }

    public int getRadius() { return radius; }
    public void setRadius(int radius) { this.radius = radius; }

    @Override
    public String toString() {
        return super.toString() + " radius=" + radius;
    }
}
