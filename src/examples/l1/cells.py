# Lesson 1 · Objects are like living cells
# Each Cell has its own state (name, position, color)
# and talks to other cells by sending messages.
# Click anywhere to move cell A.

class Cell:
    def __init__(self, name, x, y, color):
        self.name = name
        self.x = x
        self.y = y
        self.color = color

    def show(self):
        noStroke()
        fill(self.color)
        circle(self.x, self.y, 70)
        fill(0, 60)              # the nucleus
        circle(self.x, self.y, 22)
        fill(60)
        textAlign("center")
        text("Cell " + self.name, self.x, self.y + 55)

    def send_message(self, other):
        stroke(190)
        line(self.x, self.y, other.x, other.y)
        t = (frameCount % 90) / 90   # goes from 0 to 1, again and again
        noStroke()
        fill("#e0a100")
        circle(self.x + (other.x - self.x) * t, self.y + (other.y - self.y) * t, 12)

def setup():
    global a, b, c
    size(600, 400)
    a = Cell("A", 150, 220, "#8fd3a8")
    b = Cell("B", 300, 110, "#f3b4c8")
    c = Cell("C", 460, 260, "#a9c8f0")

def draw():
    background("#f4faf6")
    a.send_message(b)
    b.send_message(c)
    c.send_message(a)
    a.show()
    b.show()
    c.show()

def mousePressed():
    a.x = mouseX
    a.y = mouseY

# Try it: create a fourth cell D and make it send messages too.
