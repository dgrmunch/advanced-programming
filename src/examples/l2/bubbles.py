# Lesson 2 · Lists, encapsulation and class (static) attributes
# A class attribute (created) is shared by ALL bubbles.
from world import *
import random

class Bubble:
    created = 0  # shared by all instances

    def __init__(self, x, color):
        self._x = x
        self._y = 420
        self._radius = 8 + random.random() * 22
        self._speed = 2 + random.random() * 5
        self._color = color
        Bubble.created += 1

    def rise(self):
        self._y -= self._speed

    def get_y(self):
        return self._y

    def draw(self):
        circle(self._x, self._y, self._radius, self._color)

    def __str__(self):  # Python's version of toString()
        return f"Bubble at ({round(self._x)}, {round(self._y)})"

background("#0b2a45")
bubbles = []
colors = ["rgba(120,200,255,0.7)", "rgba(180,255,220,0.7)", "rgba(255,255,255,0.6)"]

for frame in range(120):
    if frame % 4 == 0:
        bubbles.append(Bubble(30 + random.random() * 540, colors[frame % 3]))
    clear()
    for b in bubbles:
        b.rise()
        b.draw()
    bubbles = [b for b in bubbles if b.get_y() >= -40]
    text(15, 25, f"Alive: {len(bubbles)}   Created: {Bubble.created}", "white")
    sleep(40)

print(bubbles[0])
