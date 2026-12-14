# Lesson 2 · Lists and encapsulation
# Each Bubble keeps its data "private" (a leading underscore) and offers methods to use it.
# The list grows and shrinks while the program runs.

class Bubble:
    created = 0   # a class attribute: shared by ALL bubbles (Python's "static")

    def __init__(self, x):
        self._x = x
        self._y = height + 30
        self._diameter = random(15, 50)
        self._speed = random(1, 4)
        Bubble.created += 1

    def rise(self):
        self._y -= self._speed

    def get_y(self):
        return self._y

    def show(self):
        noFill()
        stroke(180, 230, 255)
        strokeWeight(2)
        circle(self._x, self._y, self._diameter)

    def __str__(self):   # Python's toString()
        return f"Bubble at ({round(self._x)}, {round(self._y)})"

bubbles = []

def setup():
    size(600, 400)

def draw():
    global bubbles
    background("#0b2a45")
    if frameCount % 5 == 0:
        bubbles.append(Bubble(random(width)))
    for b in bubbles:
        b.rise()
        b.show()
    bubbles = [b for b in bubbles if b.get_y() >= -40]

    noStroke()
    fill(255)
    textSize(16)
    text(f"Alive: {len(bubbles)}   Created: {Bubble.created}", 15, 25)
