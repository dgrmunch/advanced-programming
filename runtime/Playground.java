// Base class of every Java sketch in the playground (students never need to see this file).
// It offers a p5/Processing-style API. Every drawing call is buffered and sent to p5.js once per frame.
public class Playground {
    // ------------------------------------------------------------- what students write
    void setup() {}
    void draw() {}
    void mousePressed() {}
    void mouseReleased() {}
    void keyPressed() {}

    // ------------------------------------------------------------- variables students can read
    public double width = 600, height = 400;
    public double mouseX = 0, mouseY = 0, pmouseX = 0, pmouseY = 0;
    public boolean mouseIsPressed = false;
    public int frameCount = 0;
    public String key = "";
    public static final double PI = Math.PI, TWO_PI = Math.PI * 2, HALF_PI = Math.PI / 2;

    // ------------------------------------------------------------- canvas and color
    public void size(double w, double h) { width = w; height = h; op("size", w, h); }
    public void background(double gray) { op("background", gray); }
    public void background(double r, double g, double b) { op("background", r, g, b); }
    public void background(String color) { op("background", color); }
    public void fill(double gray) { op("fill", gray); }
    public void fill(double gray, double alpha) { op("fill", gray, alpha); }
    public void fill(double r, double g, double b) { op("fill", r, g, b); }
    public void fill(double r, double g, double b, double a) { op("fill", r, g, b, a); }
    public void fill(String color) { op("fill", color); }
    public void noFill() { op("noFill"); }
    public void stroke(double gray) { op("stroke", gray); }
    public void stroke(double r, double g, double b) { op("stroke", r, g, b); }
    public void stroke(double r, double g, double b, double a) { op("stroke", r, g, b, a); }
    public void stroke(String color) { op("stroke", color); }
    public void noStroke() { op("noStroke"); }
    public void strokeWeight(double w) { op("strokeWeight", w); }

    // ------------------------------------------------------------- shapes
    public void circle(double x, double y, double diameter) { op("circle", x, y, diameter); }
    public void ellipse(double x, double y, double w, double h) { op("ellipse", x, y, w, h); }
    public void rect(double x, double y, double w, double h) { op("rect", x, y, w, h); }
    public void rect(double x, double y, double w, double h, double radius) { op("rect", x, y, w, h, radius); }
    public void square(double x, double y, double side) { op("square", x, y, side); }
    public void line(double x1, double y1, double x2, double y2) { op("line", x1, y1, x2, y2); }
    public void point(double x, double y) { op("point", x, y); }
    public void triangle(double x1, double y1, double x2, double y2, double x3, double y3) { op("triangle", x1, y1, x2, y2, x3, y3); }
    public void quad(double x1, double y1, double x2, double y2, double x3, double y3, double x4, double y4) { op("quad", x1, y1, x2, y2, x3, y3, x4, y4); }
    public void arc(double x, double y, double w, double h, double start, double stop) { op("arc", x, y, w, h, start, stop); }

    // ------------------------------------------------------------- text
    public void text(Object txt, double x, double y) { op("text", String.valueOf(txt), x, y); }
    public void textSize(double size) { op("textSize", size); }
    public void textAlign(String align) { op("textAlign", align); }   // "left", "center", "right"

    // ------------------------------------------------------------- transformations
    public void push() { op("push"); }
    public void pop() { op("pop"); }
    public void translate(double x, double y) { op("translate", x, y); }
    public void rotate(double angle) { op("rotate", angle); }
    public void scale(double s) { op("scale", s); }

    // ------------------------------------------------------------- animation control
    public void frameRate(double fps) { op("frameRate", fps); }
    public void noLoop() { looping = false; }
    public void loop() { looping = true; }

    // ------------------------------------------------------------- math helpers
    public double random(double max) { return Math.random() * max; }
    public double random(double min, double max) { return min + Math.random() * (max - min); }
    public double dist(double x1, double y1, double x2, double y2) { return Math.hypot(x2 - x1, y2 - y1); }
    public double map(double v, double a1, double b1, double a2, double b2) { return a2 + (v - a1) * (b2 - a2) / (b1 - a1); }
    public double constrain(double v, double lo, double hi) { return Math.max(lo, Math.min(hi, v)); }
    public double sin(double a) { return Math.sin(a); }
    public double cos(double a) { return Math.cos(a); }
    public double abs(double a) { return Math.abs(a); }
    public double sqrt(double a) { return Math.sqrt(a); }
    public int round(double a) { return (int) Math.round(a); }
    public int floor(double a) { return (int) Math.floor(a); }
    public double min(double a, double b) { return Math.min(a, b); }
    public double max(double a, double b) { return Math.max(a, b); }
    public void println(Object o) { System.out.println(o); }
    public void println() { System.out.println(); }

    // ------------------------------------------------------------- visual tests (Lesson 6)
    private int checks = 0, passed = 0;
    public void checkEqual(String name, Object expected, Object actual) {
        boolean ok;
        if (expected instanceof Number && actual instanceof Number) {
            ok = Math.abs(((Number) expected).doubleValue() - ((Number) actual).doubleValue()) < 1e-9;
        } else {
            ok = expected == null ? actual == null : expected.equals(actual);
        }
        record(name, ok, ok ? "" : "expected " + expected + " but got " + actual);
    }
    public void checkTrue(String name, boolean condition) { record(name, condition, condition ? "" : "it was false"); }
    public void checkThrows(String name, Runnable code) {
        try { code.run(); record(name, false, "no exception was thrown"); }
        catch (Exception e) { record(name, true, ""); }
    }
    public void checkSummary() {
        push(); noStroke(); textSize(20); textAlign("left");
        fill(passed == checks ? "#2e9d5b" : "#d64545");
        text(passed + " / " + checks + " tests passed", 20, height - 25);
        pop();
        println(passed + " / " + checks + " tests passed");
    }
    private void record(String name, boolean ok, String detail) {
        double x = 20 + (checks % 3) * 190, y = 20 + (checks / 3) * 90;
        push(); noStroke(); textAlign("left");
        fill(ok ? "#2e9d5b" : "#d64545"); rect(x, y, 175, 75, 8);
        fill(255); textSize(14); text((ok ? "PASS  " : "FAIL  ") + name, x + 10, y + 28);
        if (!ok) { textSize(11); text(detail, x + 10, y + 52); }
        pop();
        println((ok ? "PASS " : "FAIL ") + name + (ok ? "" : " -> " + detail));
        checks++;
        if (ok) passed++;
    }

    // ------------------------------------------------------------- plumbing (called from JavaScript)
    private final StringBuilder buffer = new StringBuilder();
    private boolean looping = true;

    private void op(String name, Object... args) {
        buffer.append(name);
        for (Object a : args) {
            buffer.append('\u001f');
            if (a instanceof Double) {
                double d = (Double) a;
                buffer.append(d == Math.rint(d) && Math.abs(d) < 1e15 ? String.valueOf((long) d) : String.valueOf(d));
            } else {
                buffer.append(String.valueOf(a).replace('\u001f', ' ').replace('\u001e', ' '));
            }
        }
        buffer.append('\u001e');
    }

    private String flush() {
        String s = buffer.toString();
        buffer.setLength(0);
        return s;
    }

    private String fail(Throwable t) {
        StringBuilder sb = new StringBuilder(t.toString());
        for (StackTraceElement e : t.getStackTrace()) {
            if (e.getClassName().endsWith(".Main") || e.getClassName().contains(".Main$")) sb.append("\n    at ").append(e);
        }
        return flush() + "error\u001f" + sb.toString().replace('\u001e', ' ') + "\u001e";
    }

    public String _setup() {
        try { setup(); } catch (Throwable t) { return fail(t); }
        return flush() + (looping ? "" : "stop\u001e");
    }

    public String _frame(double mx, double my, double pmx, double pmy, boolean pressed, int frame) {
        mouseX = mx; mouseY = my; pmouseX = pmx; pmouseY = pmy; mouseIsPressed = pressed; frameCount = frame;
        try { draw(); } catch (Throwable t) { return fail(t); }
        return flush() + (looping ? "" : "stop\u001e");
    }

    public String _event(String type, double mx, double my, String k) {
        mouseX = mx; mouseY = my; key = k;
        try {
            if (type.equals("mousePressed")) { mouseIsPressed = true; mousePressed(); }
            else if (type.equals("mouseReleased")) { mouseIsPressed = false; mouseReleased(); }
            else if (type.equals("keyPressed")) keyPressed();
        } catch (Throwable t) { return fail(t); }
        return flush();
    }
}
