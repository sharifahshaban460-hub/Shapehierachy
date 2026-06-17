/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author EL-Tx
 */
public abstract class Shape {

    protected String color;
    protected boolean filled;

    public Shape() {
        color = "white";
        filled = false;
    }

    public Shape(String color, boolean filled) {
        this.color = color;
        this.filled = filled;
    }

    public abstract double getArea();

    public abstract double getPerimeter();

    public abstract void resize(double factor)
            throws InvalidShapeException;

    @Override
    public String toString() {
        return "Color: " + color +
               ", Filled: " + filled;
    }
}