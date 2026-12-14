# Lesson 6 · The real thing: Python's unittest module also runs in the browser
# (JUnit needs a build tool, so for Java we use the visual Check helper instead.)
import unittest

class Robot:
    def __init__(self):
        self.position = 0

    def move(self, distance):
        if distance < 0:
            raise ValueError("Robots only move forward")
        self.position += distance

class TestRobot(unittest.TestCase):
    def setUp(self):
        self.robot = Robot()

    def test_starts_at_zero(self):
        self.assertEqual(self.robot.position, 0)

    def test_move_adds_distance(self):
        self.robot.move(5)
        self.robot.move(3)
        self.assertEqual(self.robot.position, 8)

    def test_cannot_move_backwards(self):
        with self.assertRaises(ValueError):
            self.robot.move(-1)

unittest.main(argv=["playground"], exit=False, verbosity=2)
