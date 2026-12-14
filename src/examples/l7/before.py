# Lesson 7 · Refactoring: BEFORE
# It works... but it smells: magic numbers, short meaningless names,
# a "type" string and the same chain of ifs in two places.
# Mission: refactor it (see "After") WITHOUT changing what you see.

class S:
    def __init__(self, k, x, y, p, q):
        self.k, self.x, self.y, self.p, self.q = k, x, y, p, q

    def d(self):
        noStroke()
        if self.k == "c":
            fill("#e76f51"); circle(self.x, self.y, self.p * 2)
        elif self.k == "r":
            fill("#2a9d8f"); rect(self.x - self.p / 2, self.y - self.q / 2, self.p, self.q)
        elif self.k == "t":
            fill("#e9c46a")
            triangle(self.x - self.p / 2, self.y + self.q / 2, self.x + self.p / 2,
                     self.y + self.q / 2, self.x, self.y - self.q / 2)

    def a(self):
        if self.k == "c":
            return 3.14159 * self.p * self.p
        elif self.k == "r":
            return self.p * self.q
        elif self.k == "t":
            return self.p * self.q / 2
        return 0

s = []

def setup():
    size(600, 400)
    s.append(S("c", 120, 200, 50, 0))
    s.append(S("r", 300, 200, 120, 80))
    s.append(S("t", 480, 200, 110, 100))

def draw():
    background("#fbfbf8")
    t = 0
    for x in s:
        x.d()
        t += x.a()
    fill(30)
    textSize(18)
    text(f"Total area: {round(t)}", 30, 370)
