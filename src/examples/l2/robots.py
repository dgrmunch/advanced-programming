# Lesson 2 · Classes, objects, methods and constructors
# Two robots from the same class. Each one has its own position and color.
# Pepito follows your mouse; the guest robot walks on its own.

class Robot:
    # Default values play the role of "constructor overloading" in Python
    def __init__(self, name="Guest", x=0, y=320, color="gray"):
        self.name = name
        self.x = x
        self.y = y
        self.color = color

    # Instance methods: they change the state of THIS robot only
    def move(self, dx, dy):
        self.x += dx
        self.y += dy

    def move_towards(self, target_x, target_y):
        self.x += (target_x - self.x) * 0.05
        self.y += (target_y - self.y) * 0.05

    def show(self):
        x, y = self.x, self.y
        noStroke()
        fill(self.color)
        rect(x - 20, y - 50, 40, 30, 6)      # head
        rect(x - 25, y - 16, 50, 40, 6)      # body
        fill(255)
        circle(x - 8, y - 36, 9)             # eyes
        circle(x + 8, y - 36, 9)
        stroke(60)
        line(x, y - 50, x, y - 62)           # antenna
        noStroke()
        fill("red")
        circle(x, y - 64, 8)
        fill(60)
        textAlign("center")
        text(self.name, x, y + 42)

def setup():
    global pepito, guest
    size(600, 400)
    pepito = Robot("Pepito", 100, 200, "#4c7bd9")
    guest = Robot()

def draw():
    background("#eef3f8")
    pepito.move_towards(mouseX, mouseY)
    guest.move(2, 0)
    if guest.x > width + 40:
        guest.x = -40
    pepito.show()
    guest.show()
