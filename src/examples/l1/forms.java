// Lesson 1 · One class (the idea), many objects (the real things)
// The class Bubble is like Plato's "form". Each new Bubble(...) is a concrete bubble.
// Click to create a new object.

Bubble[] bubbles = new Bubble[100];
int count = 0;

void setup() {
    size(600, 400);
}

void draw() {
    background("#fffaf0");
    for (int i = 0; i < count; i++) {
        bubbles[i].show();
    }
    fill(60);
    textSize(18);
    text("1 class, " + count + " objects. Click to create more!", 20, 30);
}

void mousePressed() {
    if (count < bubbles.length) {
        bubbles[count] = new Bubble(mouseX, mouseY);
        count++;
    }
}

class Bubble {
    double x, y, diameter;
    double red, green, blue;

    Bubble(double x, double y) {
        this.x = x;
        this.y = y;
        this.diameter = random(20, 80);
        this.red = random(255);
        this.green = random(255);
        this.blue = random(255);
    }

    void show() {
        noStroke();
        fill(red, green, blue, 180);
        circle(x, y, diameter);
    }
}
