// Lesson 7 · Refactoring exercise: BEFORE
// This works... but it smells: magic numbers, a "type" string and a chain of ifs.
// Your mission: refactor it (see the "After" example) WITHOUT changing the drawing.

class Shape {
    String type;
    double x, y, a, b;

    Shape(String type, double x, double y, double a, double b) {
        this.type = type; this.x = x; this.y = y; this.a = a; this.b = b;
    }

    void draw() {
        if (type.equals("circle")) {
            World.circle(x, y, a, "#e76f51");
        } else if (type.equals("rect")) {
            World.rect(x - a / 2, y - b / 2, a, b, "#2a9d8f");
        } else if (type.equals("tri")) {
            World.polygon("#e9c46a", x - a / 2, y + b / 2, x + a / 2, y + b / 2, x, y - b / 2);
        }
    }

    double area() {
        if (type.equals("circle")) return 3.14159 * a * a;
        else if (type.equals("rect")) return a * b;
        else if (type.equals("tri")) return a * b / 2;
        return 0;
    }
}

public class Main {
    public static void main(String[] args) {
        World.background("#fbfbf8");
        Shape[] s = { new Shape("circle", 100, 200, 50, 0), new Shape("rect", 250, 200, 110, 80),
                      new Shape("tri", 400, 200, 110, 100), new Shape("circle", 520, 200, 30, 0) };
        double t = 0;
        for (Shape x : s) { x.draw(); t += x.area(); }
        World.text(30, 360, "Total area: " + Math.round(t), "#333", 18);
    }
}
