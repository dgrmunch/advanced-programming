// Lesson 1 · Objects as cells exchanging messages (Alan Kay)
// Each Cell is an object: it has its own state (position, color, name)
// and it communicates with other cells only by sending messages.

class Cell {
    String name;
    double x, y;
    String color;

    Cell(String name, double x, double y, String color) {
        this.name = name;
        this.x = x;
        this.y = y;
        this.color = color;
    }

    void draw() {
        World.circle(x, y, 38, color);
        World.circle(x, y, 12, "rgba(0,0,0,0.25)"); // the nucleus
        World.text(x - 22, y + 62, name, "#333");
    }

    // Sending a message: a small dot travels from this cell to the other one
    void sendMessage(Cell other, String message, Cell[] everyone) {
        System.out.println(name + " -> " + other.name + ": " + message);
        for (int step = 0; step <= 20; step++) {
            double t = step / 20.0;
            World.clear();
            for (Cell c : everyone) c.draw();
            World.line(x, y, other.x, other.y, "#bbb");
            World.circle(x + (other.x - x) * t, y + (other.y - y) * t, 7, "#e0a100");
            World.text(20, 30, name + " says \"" + message + "\" to " + other.name, "#555");
            World.sleep(40);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        World.background("#f4faf6");

        Cell a = new Cell("Cell A", 120, 200, "#8fd3a8");
        Cell b = new Cell("Cell B", 300, 100, "#f3b4c8");
        Cell c = new Cell("Cell C", 480, 260, "#a9c8f0");
        Cell[] everyone = { a, b, c };

        a.sendMessage(b, "hello", everyone);
        b.sendMessage(c, "glucose!", everyone);
        c.sendMessage(a, "thanks", everyone);

        // Try it: create a fourth cell and make it talk to the others.
    }
}
