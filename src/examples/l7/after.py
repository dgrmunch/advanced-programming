# Lesson 7 · Refactoring exercise: AFTER
# Same drawing, same total. But now: good names, no magic numbers,
# and "replace conditional with polymorphism". Adding a new shape = adding a new class.
from world import *
from abc import ABC, abstractmethod
import math

class Shape(ABC):
    def __init__(self, x, y):
        self.x = x
        self.y = y

    @abstractmethod
    def draw(self): ...

    @abstractmethod
    def calculate_area(self): ...

class Circle(Shape):
    COLOR = "#e76f51"

    def __init__(self, x, y, radius):
        super().__init__(x, y)
        self.radius = radius

    def draw(self):
        circle(self.x, self.y, self.radius, self.COLOR)

    def calculate_area(self):
        return math.pi * self.radius ** 2

class Rectangle(Shape):
    COLOR = "#2a9d8f"

    def __init__(self, x, y, width, height):
        super().__init__(x, y)
        self.width = width
        self.height = height

    def draw(self):
        rect(self.x - self.width / 2, self.y - self.height / 2, self.width, self.height, self.COLOR)

    def calculate_area(self):
        return self.width * self.height

class Triangle(Shape):
    COLOR = "#e9c46a"

    def __init__(self, x, y, base, height):
        super().__init__(x, y)
        self.base = base
        self.height = height

    def draw(self):
        x, y, b, h = self.x, self.y, self.base, self.height
        polygon(self.COLOR, x - b / 2, y + h / 2, x + b / 2, y + h / 2, x, y - h / 2)

    def calculate_area(self):
        return self.base * self.height / 2

background("#fbfbf8")
shapes = [Circle(100, 200, 50), Rectangle(250, 200, 110, 80),
          Triangle(400, 200, 110, 100), Circle(520, 200, 30)]

total_area = sum(shape.calculate_area() for shape in shapes)
for shape in shapes:
    shape.draw()
text(30, 360, f"Total area: {round(total_area)}", "#333", 18)
# Try it: add a Hexagon class. Did you need to touch any other class?
