package com.designpatterns.creational.prototype;

/**
 * Concrete implementation of Shape - Rectangle
 * Can be cloned to create new rectangles without expensive initialization.
 *
 * @author Hassan Bazzoun
 */
public class Rectangle extends Shape {
    private int width;
    private int height;

    public Rectangle() {
        this.type = "Rectangle";
        this.color = "Blue";
        this.width = 20;
        this.height = 10;
    }

    @Override
    public void draw() {
        System.out.println("┌" + "─".repeat(width) + "┐");
        for (int i = 0; i < height; i++) {
            System.out.println("│" + " ".repeat(width) + "│");
        }
        System.out.println("└" + "─".repeat(width) + "┘");
        System.out.println(this);
    }

    public int getWidth() { return width; }
    public void setWidth(int width) { this.width = width; }
    public int getHeight() { return height; }
    public void setHeight(int height) { this.height = height; }

    @Override
    public String toString() {
        return super.toString() + " width=" + width + ", height=" + height;
    }
}
