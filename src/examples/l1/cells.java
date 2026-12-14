// Lesson 1 · Objects are like living cells
// Each Cell has its own state (name, position, color)
// and talks to other cells by sending messages.
// Click anywhere to move cell A.

Cell a, b, c;

void setup() {
    size(600, 400);
    a = new Cell("A", 150, 220, "#8fd3a8");
    b = new Cell("B", 300, 110, "#f3b4c8");
    c = new Cell("C", 460, 260, "#a9c8f0");
}

void draw() {
    background("#f4faf6");
    a.sendMessage(b);
    b.sendMessage(c);
    c.sendMessage(a);
    a.show();
    b.show();
    c.show();
}

void mousePressed() {
    a.x = mouseX;
    a.y = mouseY;
}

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

    void show() {
        noStroke();
        fill(color);
        circle(x, y, 70);
        fill(0, 60);             // the nucleus
        circle(x, y, 22);
        fill(60);
        textAlign("center");
        text("Cell " + name, x, y + 55);
    }

    void sendMessage(Cell other) {
        stroke(190);
        line(x, y, other.x, other.y);
        double t = (frameCount % 90) / 90.0;   // goes from 0 to 1, again and again
        noStroke();
        fill("#e0a100");
        circle(x + (other.x - x) * t, y + (other.y - y) * t, 12);
    }
}

// Try it: create a fourth cell D and make it send messages too.
