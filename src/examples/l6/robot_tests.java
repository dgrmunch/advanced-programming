// Lesson 6 · Test first (TDD): the tests are written, the class is not finished!
// Complete the Robot class until all tiles are green. Then watch it move.

Robot robot;

void setup() {
    size(600, 400);
    background("#f7f7f7");

    Robot r1 = new Robot();
    checkEqual("starts at x = 0", 0.0, r1.x);

    Robot r2 = new Robot();
    r2.move(5);
    r2.move(3);
    checkEqual("move adds distance", 8.0, r2.x);

    Robot r3 = new Robot();
    checkThrows("can't move backwards", () -> r3.move(-1));

    Robot r4 = new Robot();
    r4.move(1000);
    checkTrue("stays inside the world", r4.x <= 560);

    checkSummary();
    robot = new Robot();
}

void draw() {
    noStroke();
    fill("#f7f7f7");
    rect(0, 250, width, 110);
    robot.move(2);
    fill("#4c7bd9");
    rect(robot.x + 10, 280, 30, 40, 6);
}

class Robot {
    double x = 0;

    void move(double distance) {
        // TODO 1: throw an IllegalArgumentException if distance is negative
        // TODO 2: never let x go beyond 560
        x += distance;
    }
}
