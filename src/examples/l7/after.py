# Lesson 7 · Refactoring: AFTER
# Same picture, same total. But now: clear names, no magic numbers,
# and "replace conditional with polymorphism". A new shape = a new class.

class Shape:
    def __init__(self, x, y):
        self.x = x
        self.y = y

    def draw(self):
        raise NotImplementedError

    def calculate_area(self):
        raise NotImplementedError

class Circle(Shape):
    COLOR = "#e76f51"

    def __init__(self, x, y, radius):
        super().__init__(x, y)
        self.radius = radius

    def draw(self):
        noStroke(); fill(self.COLOR); circle(self.x, self.y, self.radius * 2)

    def calculate_area(self):
        return PI * self.radius ** 2

class Rectangle(Shape):
    COLOR = "#2a9d8f"

    def __init__(self, x, y, w, h):
        super().__init__(x, y)
        self.w = w
        self.h = h

    def draw(self):
        noStroke(); fill(self.COLOR); rect(self.x - self.w / 2, self.y - self.h / 2, self.w, self.h)

    def calculate_area(self):
        return self.w * self.h

class Triangle(Shape):
    COLOR = "#e9c46a"

    def __init__(self, x, y, base, h):
        super().__init__(x, y)
        self.base = base
        self.h = h

    def draw(self):
        x, y, b, h = self.x, self.y, self.base, self.h
        noStroke(); fill(self.COLOR); triangle(x - b / 2, y + h / 2, x + b / 2, y + h / 2, x, y - h / 2)

    def calculate_area(self):
        return self.base * self.h / 2

shapes = []

def setup():
    size(600, 400)
    shapes.extend([Circle(120, 200, 50), Rectangle(300, 200, 120, 80), Triangle(480, 200, 110, 100)])

def draw():
    background("#fbfbf8")
    total_area = 0
    for shape in shapes:
        shape.draw()
        total_area += shape.calculate_area()
    fill(30)
    textSize(18)
    text(f"Total area: {round(total_area)}", 30, 370)

# Try it: add a Hexagon class. Did you need to change any other class?
