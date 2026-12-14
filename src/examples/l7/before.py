# Lesson 7 · Refactoring exercise: BEFORE
# This works... but it smells: magic numbers, a "type" string and a chain of ifs.
# Your mission: refactor it (see the "After" example) WITHOUT changing the drawing.
from world import *

class Shape:
    def __init__(self, type, x, y, a, b):
        self.type, self.x, self.y, self.a, self.b = type, x, y, a, b

    def draw(self):
        if self.type == "circle":
            circle(self.x, self.y, self.a, "#e76f51")
        elif self.type == "rect":
            rect(self.x - self.a / 2, self.y - self.b / 2, self.a, self.b, "#2a9d8f")
        elif self.type == "tri":
            polygon("#e9c46a", self.x - self.a / 2, self.y + self.b / 2,
                    self.x + self.a / 2, self.y + self.b / 2, self.x, self.y - self.b / 2)

    def area(self):
        if self.type == "circle":
            return 3.14159 * self.a * self.a
        elif self.type == "rect":
            return self.a * self.b
        elif self.type == "tri":
            return self.a * self.b / 2
        return 0

background("#fbfbf8")
s = [Shape("circle", 100, 200, 50, 0), Shape("rect", 250, 200, 110, 80),
     Shape("tri", 400, 200, 110, 100), Shape("circle", 520, 200, 30, 0)]
t = 0
for x in s:
    x.draw()
    t += x.area()
text(30, 360, f"Total area: {round(t)}", "#333", 18)
