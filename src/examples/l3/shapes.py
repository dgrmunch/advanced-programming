# Lesson 3 · Inheritance and polymorphism with shapes
# Shape is abstract: it can't be drawn by itself. Each subclass knows how to draw itself.
from world import *
from abc import ABC, abstractmethod
import math

class Shape(ABC):
    def __init__(self, x, y, color):
        self.x = x
        self.y = y
        self.color = color

    @abstractmethod
    def calculate_area(self): ...

    @abstractmethod
    def draw(self): ...

    # Written ONCE in the parent class, works for every child (polymorphism)
    def describe(self):
        text(self.x - 30, self.y + 70, f"{type(self).__name__}: {round(self.calculate_area())}", "#333", 13)

class Circle(Shape):
    def __init__(self, x, y, radius, color):
        super().__init__(x, y, color)
        self.radius = radius

    def calculate_area(self):
        return math.pi * self.radius ** 2

    def draw(self):
        circle(self.x, self.y, self.radius, self.color)

class Rectangle(Shape):
    def __init__(self, x, y, width, height, color):
        super().__init__(x, y, color)
        self.width = width
        self.height = height

    def calculate_area(self):
        return self.width * self.height

    def draw(self):
        rect(self.x - self.width / 2, self.y - self.height / 2, self.width, self.height, self.color)

class Triangle(Shape):
    def __init__(self, x, y, base, height, color):
        super().__init__(x, y, color)
        self.base = base
        self.height = height

    def calculate_area(self):
        return self.base * self.height / 2

    def draw(self):
        x, y, b, h = self.x, self.y, self.base, self.height
        polygon(self.color, x - b / 2, y + h / 2, x + b / 2, y + h / 2, x, y - h / 2)

background("#fbfbf8")
shapes = [Circle(100, 150, 50, "#e76f51"), Rectangle(250, 150, 110, 80, "#2a9d8f"),
          Triangle(400, 150, 110, 100, "#e9c46a"), Circle(520, 150, 30, "#264653")]

for s in shapes:  # the loop doesn't know (or care) which shape it is
    s.draw()
    s.describe()
    sleep(400)
# Try it: add a Square class that extends Rectangle, or a Star class.
