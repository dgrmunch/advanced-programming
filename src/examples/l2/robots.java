// Lesson 2 · Classes, objects, methods and constructors
// Two robots built from the same class. Each one has its own state.

class Robot {
    String name;
    double x, y;
    String color;

    // Constructor with parameters
    Robot(String name, double x, double y, String color) {
        this.name = name;
        this.x = x;
        this.y = y;
        this.color = color;
    }

    // Constructor overloading: a default robot
    Robot() {
        this("Guest", 60, 300, "gray");
    }

    // Instance method: it changes the state of THIS robot only
    void move(double dx, double dy) {
        x += dx;
        y += dy;
    }

    void draw() {
        World.rect(x - 20, y - 50, 40, 30, color);        // head
        World.circle(x - 8, y - 36, 4, "white");          // eyes
        World.circle(x + 8, y - 36, 4, "white");
        World.line(x, y - 50, x, y - 62, "#333");         // antenna
        World.circle(x, y - 64, 4, "red");
        World.rect(x - 25, y - 18, 50, 40, color);        // body
        World.text(x - 22, y + 40, name, "#333", 13);
    }
}

public class Main {
    public static void main(String[] args) {
        World.background("#eef3f8");
        Robot pepito = new Robot("Pepito", 60, 150, "#4c7bd9");
        Robot guest = new Robot();                         // default constructor

        for (int i = 0; i < 40; i++) {
            World.clear();
            pepito.move(11, 0);
            guest.move(8, -3);
            pepito.draw();
            guest.draw();
            World.sleep(50);
        }
        System.out.println("Pepito ended at x = " + pepito.x);
        System.out.println(guest.name + " ended at x = " + guest.x);
    }
}
