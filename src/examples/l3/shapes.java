// Lesson 3 · Inheritance and polymorphism with shapes
// Shape is abstract: it can't be drawn by itself. Each subclass knows how to draw itself.
import java.util.ArrayList;

abstract class Shape {
    protected double x, y;
    protected String color;

    public Shape(double x, double y, String color) {
        this.x = x;
        this.y = y;
        this.color = color;
    }

    public abstract double calculateArea();
    public abstract void draw();

    // Written ONCE in the parent class, works for every child (polymorphism)
    public void describe() {
        World.text(x - 30, y + 70, getClass().getSimpleName() + ": " + Math.round(calculateArea()), "#333", 13);
    }
}

class Circle extends Shape {
    private double radius;

    public Circle(double x, double y, double radius, String color) {
        super(x, y, color);
        this.radius = radius;
    }

    @Override public double calculateArea() { return Math.PI * radius * radius; }
    @Override public void draw() { World.circle(x, y, radius, color); }
}

class Rectangle extends Shape {
    private double width, height;

    public Rectangle(double x, double y, double width, double height, String color) {
        super(x, y, color);
        this.width = width;
        this.height = height;
    }

    @Override public double calculateArea() { return width * height; }
    @Override public void draw() { World.rect(x - width / 2, y - height / 2, width, height, color); }
}

class Triangle extends Shape {
    private double base, height;

    public Triangle(double x, double y, double base, double height, String color) {
        super(x, y, color);
        this.base = base;
        this.height = height;
    }

    @Override public double calculateArea() { return base * height / 2; }
    @Override public void draw() {
        World.polygon(color, x - base / 2, y + height / 2, x + base / 2, y + height / 2, x, y - height / 2);
    }
}

public class Main {
    public static void main(String[] args) {
        World.background("#fbfbf8");
        ArrayList<Shape> shapes = new ArrayList<>();
        shapes.add(new Circle(100, 150, 50, "#e76f51"));
        shapes.add(new Rectangle(250, 150, 110, 80, "#2a9d8f"));
        shapes.add(new Triangle(400, 150, 110, 100, "#e9c46a"));
        shapes.add(new Circle(520, 150, 30, "#264653"));

        for (Shape s : shapes) {   // the loop doesn't know (or care) which shape it is
            s.draw();
            s.describe();
            World.sleep(400);
        }
        // Try it: add a Square class that extends Rectangle, or a Star class.
    }
}
