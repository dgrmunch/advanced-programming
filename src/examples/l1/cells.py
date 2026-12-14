# Lesson 1 · Objects as cells exchanging messages (Alan Kay)
# Each Cell is an object: it has its own state (position, color, name)
# and it communicates with other cells only by sending messages.
from world import *

class Cell:
    def __init__(self, name, x, y, color):
        self.name = name
        self.x = x
        self.y = y
        self.color = color

    def draw(self):
        circle(self.x, self.y, 38, self.color)
        circle(self.x, self.y, 12, "rgba(0,0,0,0.25)")  # the nucleus
        text(self.x - 22, self.y + 62, self.name, "#333")

    # Sending a message: a small dot travels from this cell to the other one
    def send_message(self, other, message, everyone):
        print(f"{self.name} -> {other.name}: {message}")
        for step in range(21):
            t = step / 20
            clear()
            for c in everyone:
                c.draw()
            line(self.x, self.y, other.x, other.y, "#bbb")
            circle(self.x + (other.x - self.x) * t, self.y + (other.y - self.y) * t, 7, "#e0a100")
            text(20, 30, f'{self.name} says "{message}" to {other.name}', "#555")
            sleep(40)

background("#f4faf6")

a = Cell("Cell A", 120, 200, "#8fd3a8")
b = Cell("Cell B", 300, 100, "#f3b4c8")
c = Cell("Cell C", 480, 260, "#a9c8f0")
everyone = [a, b, c]

a.send_message(b, "hello", everyone)
b.send_message(c, "glucose!", everyone)
c.send_message(a, "thanks", everyone)

# Try it: create a fourth cell and make it talk to the others.
