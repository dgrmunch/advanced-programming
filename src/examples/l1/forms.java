// Lesson 1 · Plato and Aristotle: one class (the "form"), many objects (its "actualizations")
// The class Circle is the universal idea. Each "new Circle(...)" is a concrete circle.

class Circle {
    double x, y, radius;
    String color;

    Circle(double x, double y, double radius, String color) {
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.color = color;
    }

    double calculateArea() {
        return Math.PI * radius * radius;
    }

    void draw() {
        World.circle(x, y, radius, color);
    }
}

public class Main {
    public static void main(String[] args) {
        World.background("#fffaf0");
        String[] palette = { "#e76f51", "#f4a261", "#e9c46a", "#2a9d8f", "#264653" };

        for (int i = 0; i < 15; i++) {
            Circle c = new Circle(
                40 + Math.random() * 520,
                60 + Math.random() * 300,
                10 + Math.random() * 40,
                palette[i % palette.length]);
            c.draw();
            System.out.println("Object #" + (i + 1) + " -> area " + Math.round(c.calculateArea()));
            World.sleep(150);
        }
        World.text(20, 30, "1 class, 15 objects", "#333", 20);
    }
}
