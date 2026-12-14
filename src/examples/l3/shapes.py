# Lesson 3 · Inheritance and polymorphism
# Shape only says "every shape can be drawn and has an area".
# Each subclass decides HOW. Click to add a random shape.

class Shape:
    def __init__(self, x, y, color):
        self.x = x
        self.y = y
        self.color = color

    def calculate_area(self):
        raise NotImplementedError

    def draw(self):
        raise NotImplementedError

    # Inherited by every shape: written once, works for all
    def wobble(self):
        self.x += random(-1, 1)
        self.y += random(-1, 1)

class Circle(Shape):
    def __init__(self, x, y, radius, color):
        super().__init__(x, y, color)
        self.radius = radius

    def calculate_area(self):
        return PI * self.radius ** 2

    def draw(self):
        noStroke()
        fill(self.color)
        circle(self.x, self.y, self.radius * 2)

class Rectangle(Shape):
    def __init__(self, x, y, w, h, color):
        super().__init__(x, y, color)
        self.w = w
        self.h = h

    def calculate_area(self):
        return self.w * self.h

    def draw(self):
        noStroke()
        fill(self.color)
        rect(self.x - self.w / 2, self.y - self.h / 2, self.w, self.h)

class Triangle(Shape):
    def __init__(self, x, y, base, h, color):
        super().__init__(x, y, color)
        self.base = base
        self.h = h

    def calculate_area(self):
        return self.base * self.h / 2

    def draw(self):
        noStroke()
        fill(self.color)
        x, y, b, h = self.x, self.y, self.base, self.h
        triangle(x - b / 2, y + h / 2, x + b / 2, y + h / 2, x, y - h / 2)

shapes = []

def setup():
    size(600, 400)
    shapes.append(Circle(120, 200, 50, "#e76f51"))
    shapes.append(Rectangle(300, 200, 120, 80, "#2a9d8f"))
    shapes.append(Triangle(480, 200, 110, 100, "#e9c46a"))

def draw():
    background("#fbfbf8")
    for s in shapes:   # the loop doesn't know (or care) which shape it is
        s.wobble()
        s.draw()

def mousePressed():
    r = random(3)
    if r < 1:
        shapes.append(Circle(mouseX, mouseY, random(15, 40), "#e76f51"))
    elif r < 2:
        shapes.append(Rectangle(mouseX, mouseY, random(30, 90), random(30, 90), "#2a9d8f"))
    else:
        shapes.append(Triangle(mouseX, mouseY, random(30, 90), random(30, 90), "#e9c46a"))

# Try it: create a Square class that extends Rectangle.
