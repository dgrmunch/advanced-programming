// Lesson 7 · Refactoring: AFTER
// Same picture, same total. But now: clear names, no magic numbers,
// and "replace conditional with polymorphism". A new shape = a new class.
import java.util.ArrayList;

ArrayList<Shape> shapes = new ArrayList<>();

void setup() {
    size(600, 400);
    shapes.add(new Circle(120, 200, 50));
    shapes.add(new Rectangle(300, 200, 120, 80));
    shapes.add(new Triangle(480, 200, 110, 100));
}

void draw() {
    background("#fbfbf8");
    double totalArea = 0;
    for (Shape shape : shapes) {
        shape.draw();
        totalArea += shape.calculateArea();
    }
    fill(30);
    textSize(18);
    text("Total area: " + round(totalArea), 30, 370);
}

abstract class Shape {
    final double x, y;

    Shape(double x, double y) {
        this.x = x;
        this.y = y;
    }

    abstract void draw();
    abstract double calculateArea();
}

class Circle extends Shape {
    final String COLOR = "#e76f51";
    final double radius;

    Circle(double x, double y, double radius) {
        super(x, y);
        this.radius = radius;
    }

    void draw() { noStroke(); fill(COLOR); circle(x, y, radius * 2); }
    double calculateArea() { return PI * radius * radius; }
}

class Rectangle extends Shape {
    final String COLOR = "#2a9d8f";
    final double w, h;

    Rectangle(double x, double y, double w, double h) {
        super(x, y);
        this.w = w;
        this.h = h;
    }

    void draw() { noStroke(); fill(COLOR); rect(x - w / 2, y - h / 2, w, h); }
    double calculateArea() { return w * h; }
}

class Triangle extends Shape {
    final String COLOR = "#e9c46a";
    final double base, h;

    Triangle(double x, double y, double base, double h) {
        super(x, y);
        this.base = base;
        this.h = h;
    }

    void draw() { noStroke(); fill(COLOR); triangle(x - base / 2, y + h / 2, x + base / 2, y + h / 2, x, y - h / 2); }
    double calculateArea() { return base * h / 2; }
}

// Try it: add a Hexagon class. Did you need to change any other class?
