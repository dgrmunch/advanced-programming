# Lesson 6 · Test first (TDD): the tests are written, the class is not finished!
# Complete the Robot class until all tiles are green. Then watch it move.

class Robot:
    def __init__(self):
        self.x = 0

    def move(self, distance):
        # TODO 1: raise a ValueError if distance is negative
        # TODO 2: never let x go beyond 560
        self.x += distance

def setup():
    global robot
    size(600, 400)
    background("#f7f7f7")

    r1 = Robot()
    checkEqual("starts at x = 0", 0, r1.x)

    r2 = Robot()
    r2.move(5)
    r2.move(3)
    checkEqual("move adds distance", 8, r2.x)

    r3 = Robot()
    checkRaises("can't move backwards", ValueError, lambda: r3.move(-1))

    r4 = Robot()
    r4.move(1000)
    checkTrue("stays inside the world", r4.x <= 560)

    checkSummary()
    robot = Robot()

def draw():
    noStroke()
    fill("#f7f7f7")
    rect(0, 250, width, 110)
    robot.move(2)
    fill("#4c7bd9")
    rect(robot.x + 10, 280, 30, 40, 6)
