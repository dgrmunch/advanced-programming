// Visual world for the Advanced Programming playground.
// Every call sends a small drawing instruction to the page, which draws it on the canvas.
public class World {
    static void cmd(String s) { System.out.println("@@W " + s); System.out.flush(); }
    static String esc(Object o) {
        String s = String.valueOf(o).replace("|", "/").replace("\n", " ");
        StringBuilder sb = new StringBuilder();
        for (char ch : s.toCharArray()) {  // non-ASCII characters (emojis, accents) travel as escape codes
            if (ch < 128) sb.append(ch); else sb.append(String.format("\\u%04x", (int) ch));
        }
        return sb.toString();
    }
    static String n(double d) { return String.valueOf(Math.round(d * 100) / 100.0); }

    /** Size of the world in pixels (default 600 x 400). */
    public static void size(int width, int height) { cmd("size|" + width + "|" + height); }
    /** Background color, e.g. "white", "#fdf6e3". */
    public static void background(String color) { cmd("bg|" + esc(color)); }
    /** Erases everything (use it before drawing a new animation frame). */
    public static void clear() { cmd("clear"); }
    /** Waits some milliseconds before drawing what comes next (animations). */
    public static void sleep(int ms) { cmd("sleep|" + ms); }

    public static void circle(double x, double y, double radius, String color) {
        cmd("circle|" + n(x) + "|" + n(y) + "|" + n(radius) + "|" + esc(color));
    }
    public static void rect(double x, double y, double width, double height, String color) {
        cmd("rect|" + n(x) + "|" + n(y) + "|" + n(width) + "|" + n(height) + "|" + esc(color));
    }
    public static void line(double x1, double y1, double x2, double y2, String color) {
        cmd("line|" + n(x1) + "|" + n(y1) + "|" + n(x2) + "|" + n(y2) + "|" + esc(color));
    }
    /** A polygon: World.polygon("red", x1, y1, x2, y2, x3, y3, ...) */
    public static void polygon(String color, double... points) {
        StringBuilder sb = new StringBuilder("polygon|" + esc(color));
        for (double p : points) sb.append("|").append(n(p));
        cmd(sb.toString());
    }
    public static void text(double x, double y, Object text, String color) { text(x, y, text, color, 16); }
    public static void text(double x, double y, Object text, String color, int size) {
        cmd("text|" + n(x) + "|" + n(y) + "|" + size + "|" + esc(color) + "|" + esc(text));
    }
}

/** Tiny visual test helper (Lesson 6). Each check is drawn as a green or red tile. */
class Check {
    static int count = 0, passed = 0;

    static void equal(String name, Object expected, Object actual) {
        boolean ok;
        if (expected instanceof Number && actual instanceof Number) {
            ok = Math.abs(((Number) expected).doubleValue() - ((Number) actual).doubleValue()) < 1e-9;
        } else {
            ok = expected == null ? actual == null : expected.equals(actual);
        }
        record(name, ok, ok ? "" : "expected " + expected + " but got " + actual);
    }

    static void isTrue(String name, boolean condition) {
        record(name, condition, condition ? "" : "condition was false");
    }

    static void throwsException(String name, Runnable code) {
        try {
            code.run();
            record(name, false, "no exception was thrown");
        } catch (Exception e) {
            record(name, true, "");
        }
    }

    static void record(String name, boolean ok, String detail) {
        int col = count % 3, row = count / 3;
        double x = 20 + col * 190, y = 20 + row * 90;
        World.rect(x, y, 175, 75, ok ? "#2e9d5b" : "#d64545");
        World.text(x + 10, y + 28, (ok ? "PASS  " : "FAIL  ") + name, "white", 14);
        if (!ok) World.text(x + 10, y + 52, detail, "white", 11);
        System.out.println((ok ? "PASS " : "FAIL ") + name + (ok ? "" : " -> " + detail));
        count++;
        if (ok) passed++;
    }

    static void summary() {
        String msg = passed + " / " + count + " tests passed";
        World.text(20, 380, msg, passed == count ? "#2e9d5b" : "#d64545", 20);
        System.out.println(msg);
    }
}
