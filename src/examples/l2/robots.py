# Lesson 2 · Classes, objects, methods and constructors
# Two robots built from the same class. Each one has its own state.
from world import *

class Robot:
    # In Python, "constructor overloading" is done with default values
    def __init__(self, name="Guest", x=60, y=300, color="gray"):
        self.name = name
        self.x = x
        self.y = y
        self.color = color

    # Instance method: it changes the state of THIS robot only
    def move(self, dx, dy):
        self.x += dx
        self.y += dy

    def draw(self):
        x, y = self.x, self.y
        rect(x - 20, y - 50, 40, 30, self.color)   # head
        circle(x - 8, y - 36, 4, "white")          # eyes
        circle(x + 8, y - 36, 4, "white")
        line(x, y - 50, x, y - 62, "#333")         # antenna
        circle(x, y - 64, 4, "red")
        rect(x - 25, y - 18, 50, 40, self.color)   # body
        text(x - 22, y + 40, self.name, "#333", 13)

background("#eef3f8")
pepito = Robot("Pepito", 60, 150, "#4c7bd9")
guest = Robot()                                    # default values

for i in range(40):
    clear()
    pepito.move(11, 0)
    guest.move(8, -3)
    pepito.draw()
    guest.draw()
    sleep(50)

print("Pepito ended at x =", pepito.x)
print(guest.name, "ended at x =", guest.x)
