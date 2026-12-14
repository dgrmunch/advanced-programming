# Lesson 3 · A polymorphic zoo: same message, different answers
# In Python, duck typing: if it can swim(), it's a swimmer.
from world import *

class Animal:
    def __init__(self, name, x, y):
        self.name = name
        self.x = x
        self.y = y

    def emoji(self):
        raise NotImplementedError

    def sound(self):
        raise NotImplementedError

    def draw(self):
        text(self.x, self.y, self.emoji(), "black", 60)
        text(self.x, self.y + 30, self.name, "#333", 14)

    def make_sound(self):
        rect(self.x - 5, self.y - 110, 120, 36, "white")
        text(self.x + 5, self.y - 85, self.sound(), "#2f5d8a", 18)

class Dog(Animal):
    def emoji(self): return "🐶"
    def sound(self): return "Woof!"

class Cat(Animal):
    def emoji(self): return "🐱"
    def sound(self): return "Meow!"

class Duck(Animal):
    def emoji(self): return "🦆"
    def sound(self): return "Quack!"
    def swim(self):
        rect(self.x - 20, self.y + 40, 110, 14, "#7cc4f0")
        text(self.x, self.y + 75, self.name + " swims", "#1d6fa5", 13)

background("#f6f1e7")
zoo = [Dog("Toby", 40, 250), Cat("Luna", 220, 250), Duck("Donna", 400, 250)]

for a in zoo:
    a.draw()
sleep(500)

for a in zoo:
    a.make_sound()            # each object decides how to answer
    if hasattr(a, "swim"):
        a.swim()
    sleep(700)
# Try it: add a Fish or a Cow.
