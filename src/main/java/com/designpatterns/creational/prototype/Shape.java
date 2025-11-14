package com.designpatterns.creational.prototype;

/**
 * Prototype interface that all shapes must implement.
 * Cloneable interface allows objects to be cloned.
 *
 * @author Hassan Bazzoun
 */
public abstract class Shape implements Cloneable {
    protected String id;
    protected String type;
    protected String color;
    protected int x;
    protected int y;

    /**
     * Clone method - creates a copy of the object
     * This is the heart of Prototype pattern!
     */
    @Override
    public Shape clone() {
        try {
            return (Shape) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Clone not supported", e);
        }
    }

    /**
     * Abstract method that subclasses must implement
     */
    public abstract void draw();

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getType() { return type; }
    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
    public int getX() { return x; }
    public void setX(int x) { this.x = x; }
    public int getY() { return y; }
    public void setY(int y) { this.y = y; }

    @Override
    public String toString() {
        return type + " [id=" + id + ", color=" + color + ", position=(" + x + "," + y + ")]";
    }
}
