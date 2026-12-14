// Lesson 2 · ArrayList, encapsulation and static members
// Every Bubble is private inside; a static counter is shared by ALL bubbles.
import java.util.ArrayList;

class Bubble {
    private double x, y, radius, speed;
    private String color;
    static int created = 0; // shared by all instances

    public Bubble(double x, String color) {
        this.x = x;
        this.y = 420;
        this.radius = 8 + Math.random() * 22;
        this.speed = 2 + Math.random() * 5;
        this.color = color;
        created++;
    }

    public void rise() { y -= speed; }
    public double getY() { return y; }
    public void draw() { World.circle(x, y, radius, color); }

    @Override
    public String toString() {
        return "Bubble at (" + Math.round(x) + ", " + Math.round(y) + ")";
    }
}

public class Main {
    public static void main(String[] args) {
        World.background("#0b2a45");
        ArrayList<Bubble> bubbles = new ArrayList<>();
        String[] colors = { "rgba(120,200,255,0.7)", "rgba(180,255,220,0.7)", "rgba(255,255,255,0.6)" };

        for (int frame = 0; frame < 120; frame++) {
            if (frame % 4 == 0) bubbles.add(new Bubble(30 + Math.random() * 540, colors[frame % 3]));
            World.clear();
            for (Bubble b : bubbles) {
                b.rise();
                b.draw();
            }
            bubbles.removeIf(b -> b.getY() < -40); // remove the ones that left the screen
            World.text(15, 25, "Alive: " + bubbles.size() + "   Created: " + Bubble.created, "white");
            World.sleep(40);
        }
        System.out.println(bubbles.get(0));
    }
}
