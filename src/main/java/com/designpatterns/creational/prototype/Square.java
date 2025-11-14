package com.designpatterns.creational.prototype;

/**
 * Concrete implementation of Shape - Square
 * Can be cloned to create new squares without expensive initialization.
 *
 * @author Hassan Bazzoun
 */
public class Square extends Shape {
    private int side;

    public Square() {
        this.type = "Square";
        this.color = "Green";
        this.side = 15;
    }

    @Override
    public void draw() {
        System.out.println("┌" + "─".repeat(side) + "┐");
        for (int i = 0; i < side; i++) {
            System.out.println("│" + " ".repeat(side) + "│");
        }
        System.out.println("└" + "─".repeat(side) + "┘");
        System.out.println(this);
    }

    public int getSide() { return side; }
    public void setSide(int side) { this.side = side; }

    @Override
    public String toString() {
        return super.toString() + " side=" + side;
    }
}
