import java.util.ArrayList;
// Lesson 7 · Refactoring: BEFORE
// It works... but it smells: magic numbers, short meaningless names,
// a "type" string and the same chain of ifs in two places.
// Mission: refactor it (see "After") WITHOUT changing what you see.

ArrayList<S> s = new ArrayList<>();

void setup() {
    size(600, 400);
    s.add(new S("c", 120, 200, 50, 0));
    s.add(new S("r", 300, 200, 120, 80));
    s.add(new S("t", 480, 200, 110, 100));
}

void draw() {
    background("#fbfbf8");
    double t = 0;
    for (S x : s) {
        x.d();
        t += x.a();
    }
    fill(30);
    textSize(18);
    text("Total area: " + round(t), 30, 370);
}

class S {
    String k;
    double x, y, p, q;

    S(String k, double x, double y, double p, double q) {
        this.k = k; this.x = x; this.y = y; this.p = p; this.q = q;
    }

    void d() {
        noStroke();
        if (k.equals("c")) { fill("#e76f51"); circle(x, y, p * 2); }
        else if (k.equals("r")) { fill("#2a9d8f"); rect(x - p / 2, y - q / 2, p, q); }
        else if (k.equals("t")) { fill("#e9c46a"); triangle(x - p / 2, y + q / 2, x + p / 2, y + q / 2, x, y - q / 2); }
    }

    double a() {
        if (k.equals("c")) return 3.14159 * p * p;
        else if (k.equals("r")) return p * q;
        else if (k.equals("t")) return p * q / 2;
        return 0;
    }
}
