# Lesson 1 · Plato and Aristotle: one class (the "form"), many objects (its "actualizations")
# The class Circle is the universal idea. Each Circle(...) is a concrete circle.
from world import *
import math, random

class Circle:
    def __init__(self, x, y, radius, color):
        self.x = x
        self.y = y
        self.radius = radius
        self.color = color

    def calculate_area(self):
        return math.pi * self.radius ** 2

    def draw(self):
        circle(self.x, self.y, self.radius, self.color)

background("#fffaf0")
palette = ["#e76f51", "#f4a261", "#e9c46a", "#2a9d8f", "#264653"]

for i in range(15):
    c = Circle(40 + random.random() * 520, 60 + random.random() * 300,
               10 + random.random() * 40, palette[i % len(palette)])
    c.draw()
    print(f"Object #{i + 1} -> area {round(c.calculate_area())}")
    sleep(150)

text(20, 30, "1 class, 15 objects", "#333", 20)
