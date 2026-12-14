# Lesson 3 · A polymorphic zoo
# Same message (make_sound), different answers. Click an animal to make it speak.
# In Python, "duck typing": if it has a swim() method, it can swim.

class Animal:
    def __init__(self, name, x):
        self.name = name
        self.x = x
        self.y = 200
        self.bubble_timer = 0

    def sound(self):
        raise NotImplementedError

    def color(self):
        raise NotImplementedError

    def talk(self):
        self.bubble_timer = 60
        print(f"{self.name}: {self.sound()}")

    def show(self):
        noStroke()
        fill(self.color())
        circle(self.x, self.y, 90)              # body
        fill(30)
        circle(self.x - 15, self.y - 10, 9)     # eyes
        circle(self.x + 15, self.y - 10, 9)
        fill(60)
        textAlign("center")
        text(self.name, self.x, self.y + 70)
        if self.bubble_timer > 0:
            fill(255)
            rect(self.x - 50, self.y - 105, 100, 36, 10)
            fill("#2f5d8a")
            text(self.sound(), self.x, self.y - 82)
            self.bubble_timer -= 1

class Dog(Animal):
    def sound(self): return "Woof!"
    def color(self): return "#c8a27a"

class Cat(Animal):
    def sound(self): return "Meow!"
    def color(self): return "#9a9a9a"

class Duck(Animal):
    def sound(self): return "Quack!"
    def color(self): return "#f2c94c"
    def swim(self):
        self.y = 270 + sin(frameCount * 0.05) * 6

zoo = []

def setup():
    size(600, 400)
    zoo.extend([Dog("Toby", 110), Cat("Luna", 300), Duck("Donna", 490)])

def draw():
    background("#f6f1e7")
    noStroke()
    fill("#7cc4f0")
    rect(0, 300, width, 100)   # the pond
    for a in zoo:
        a.show()
        if hasattr(a, "swim"):
            a.swim()

def mousePressed():
    for a in zoo:
        if dist(mouseX, mouseY, a.x, a.y) < 60:
            a.talk()

# Try it: add a Fish that can swim, or a Cow.
