// Lesson 3 · Inheritance and polymorphism
// Shape is abstract: it only says "every shape can be drawn and has an area".
// Each subclass decides HOW. Click to add a random shape.
import java.util.ArrayList;

ArrayList<Shape> shapes = new ArrayList<>();

void setup() {
    size(600, 400);
    shapes.add(new Circle(120, 200, 50, "#e76f51"));
    shapes.add(new Rectangle(300, 200, 120, 80, "#2a9d8f"));
    shapes.add(new Triangle(480, 200, 110, 100, "#e9c46a"));
}

void draw() {
    background("#fbfbf8");
    for (Shape s : shapes) {      // the loop doesn't know (or care) which shape it is
        s.wobble();
        s.draw();
    }
}

void mousePressed() {
    double r = random(3);
    if (r < 1) shapes.add(new Circle(mouseX, mouseY, random(15, 40), "#e76f51"));
    else if (r < 2) shapes.add(new Rectangle(mouseX, mouseY, random(30, 90), random(30, 90), "#2a9d8f"));
    else shapes.add(new Triangle(mouseX, mouseY, random(30, 90), random(30, 90), "#e9c46a"));
}

abstract class Shape {
    protected double x, y;
    protected String color;

    Shape(double x, double y, String color) {
        this.x = x;
        this.y = y;
        this.color = color;
    }

    abstract double calculateArea();
    abstract void draw();

    // Inherited by every shape: written once, works for all
    void wobble() {
        x += random(-1, 1);
        y += random(-1, 1);
    }
}

class Circle extends Shape {
    double radius;

    Circle(double x, double y, double radius, String color) {
        super(x, y, color);
        this.radius = radius;
    }

    double calculateArea() { return PI * radius * radius; }

    void draw() {
        noStroke();
        fill(color);
        circle(x, y, radius * 2);
    }
}

class Rectangle extends Shape {
    double w, h;

    Rectangle(double x, double y, double w, double h, String color) {
        super(x, y, color);
        this.w = w;
        this.h = h;
    }

    double calculateArea() { return w * h; }

    void draw() {
        noStroke();
        fill(color);
        rect(x - w / 2, y - h / 2, w, h);
    }
}

class Triangle extends Shape {
    double base, h;

    Triangle(double x, double y, double base, double h, String color) {
        super(x, y, color);
        this.base = base;
        this.h = h;
    }

    double calculateArea() { return base * h / 2; }

    void draw() {
        noStroke();
        fill(color);
        triangle(x - base / 2, y + h / 2, x + base / 2, y + h / 2, x, y - h / 2);
    }
}

// Try it: create a Square class that extends Rectangle.
