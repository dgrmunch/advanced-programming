// Lesson 2 · Classes, objects, methods and constructors
// Two robots from the same class. Each one has its own position and color.
// Pepito follows your mouse; the guest robot walks on its own.

Robot pepito, guest;

void setup() {
    size(600, 400);
    pepito = new Robot("Pepito", 100, 200, "#4c7bd9");   // constructor with parameters
    guest = new Robot();                                 // constructor without parameters
}

void draw() {
    background("#eef3f8");
    pepito.moveTowards(mouseX, mouseY);
    guest.move(2, 0);
    if (guest.x > width + 40) guest.x = -40;
    pepito.show();
    guest.show();
}

class Robot {
    String name;
    double x, y;
    String color;

    Robot(String name, double x, double y, String color) {
        this.name = name;
        this.x = x;
        this.y = y;
        this.color = color;
    }

    // Constructor overloading: a robot with default values
    Robot() {
        this("Guest", 0, 320, "gray");
    }

    // Instance methods: they change the state of THIS robot only
    void move(double dx, double dy) {
        x += dx;
        y += dy;
    }

    void moveTowards(double targetX, double targetY) {
        x += (targetX - x) * 0.05;
        y += (targetY - y) * 0.05;
    }

    void show() {
        noStroke();
        fill(color);
        rect(x - 20, y - 50, 40, 30, 6);      // head
        rect(x - 25, y - 16, 50, 40, 6);      // body
        fill(255);
        circle(x - 8, y - 36, 9);             // eyes
        circle(x + 8, y - 36, 9);
        stroke(60);
        line(x, y - 50, x, y - 62);           // antenna
        noStroke();
        fill("red");
        circle(x, y - 64, 8);
        fill(60);
        textAlign("center");
        text(name, x, y + 42);
    }
}
