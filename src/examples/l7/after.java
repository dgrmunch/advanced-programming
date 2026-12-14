// Lesson 7 · Refactoring exercise: AFTER
// Same drawing, same total. But now: good names, no magic numbers,
// and "replace conditional with polymorphism". Adding a new shape = adding a new class.

abstract class Shape {
    protected final double x, y;

    Shape(double x, double y) {
        this.x = x;
        this.y = y;
    }

    abstract void draw();
    abstract double calculateArea();
}

class Circle extends Shape {
    private static final String COLOR = "#e76f51";
    private final double radius;

    Circle(double x, double y, double radius) { super(x, y); this.radius = radius; }

    void draw() { World.circle(x, y, radius, COLOR); }
    double calculateArea() { return Math.PI * radius * radius; }
}

class Rectangle extends Shape {
    private static final String COLOR = "#2a9d8f";
    private final double width, height;

    Rectangle(double x, double y, double width, double height) {
        super(x, y);
        this.width = width;
        this.height = height;
    }

    void draw() { World.rect(x - width / 2, y - height / 2, width, height, COLOR); }
    double calculateArea() { return width * height; }
}

class Triangle extends Shape {
    private static final String COLOR = "#e9c46a";
    private final double base, height;

    Triangle(double x, double y, double base, double height) {
        super(x, y);
        this.base = base;
        this.height = height;
    }

    void draw() {
        World.polygon(COLOR, x - base / 2, y + height / 2, x + base / 2, y + height / 2, x, y - height / 2);
    }
    double calculateArea() { return base * height / 2; }
}

public class Main {
    public static void main(String[] args) {
        World.background("#fbfbf8");
        Shape[] shapes = { new Circle(100, 200, 50), new Rectangle(250, 200, 110, 80),
                           new Triangle(400, 200, 110, 100), new Circle(520, 200, 30) };

        double totalArea = 0;
        for (Shape shape : shapes) {
            shape.draw();
            totalArea += shape.calculateArea();
        }
        World.text(30, 360, "Total area: " + Math.round(totalArea), "#333", 18);
        // Try it: add a Hexagon class. Did you need to touch any other class?
    }
}
