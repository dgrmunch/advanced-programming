# Lesson 1 · One class (the idea), many objects (the real things)
# The class Bubble is like Plato's "form". Each Bubble(...) is a concrete bubble.
# Click to create a new object.

class Bubble:
    def __init__(self, x, y):
        self.x = x
        self.y = y
        self.diameter = random(20, 80)
        self.red = random(255)
        self.green = random(255)
        self.blue = random(255)

    def show(self):
        noStroke()
        fill(self.red, self.green, self.blue, 180)
        circle(self.x, self.y, self.diameter)

bubbles = []

def setup():
    size(600, 400)

def draw():
    background("#fffaf0")
    for b in bubbles:
        b.show()
    fill(60)
    textSize(18)
    text(f"1 class, {len(bubbles)} objects. Click to create more!", 20, 30)

def mousePressed():
    bubbles.append(Bubble(mouseX, mouseY))
