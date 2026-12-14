// Lesson 2 · ArrayList and encapsulation
// Each Bubble keeps its data private and offers methods to use it.
// The list grows and shrinks while the program runs.
import java.util.ArrayList;

ArrayList<Bubble> bubbles = new ArrayList<>();
int created = 0;   // a counter shared by the whole sketch

void setup() {
    size(600, 400);
}

void draw() {
    background("#0b2a45");
    if (frameCount % 5 == 0) {
        bubbles.add(new Bubble(random(width)));
        created++;
    }
    for (Bubble b : bubbles) {
        b.rise();
        b.show();
    }
    bubbles.removeIf(b -> b.getY() < -40);   // remove the ones that left the screen

    fill(255);
    textSize(16);
    text("Alive: " + bubbles.size() + "   Created: " + created, 15, 25);
}

class Bubble {
    private double x, y, diameter, speed;

    public Bubble(double x) {
        this.x = x;
        this.y = height + 30;
        this.diameter = random(15, 50);
        this.speed = random(1, 4);
    }

    public void rise() { y -= speed; }
    public double getY() { return y; }

    public void show() {
        noFill();
        stroke(180, 230, 255);
        strokeWeight(2);
        circle(x, y, diameter);
    }

    @Override
    public String toString() {
        return "Bubble at (" + round(x) + ", " + round(y) + ")";
    }
}
