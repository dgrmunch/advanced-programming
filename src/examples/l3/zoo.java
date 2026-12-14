// Lesson 3 · A polymorphic zoo
// Same message (makeSound), different answers. Click an animal to make it speak.
// The interface Swimmer adds a capability on top of the "is a" family tree.

interface Swimmer {
    void swim();
}

Animal[] zoo;

void setup() {
    size(600, 400);
    zoo = new Animal[] { new Dog("Toby", 110), new Cat("Luna", 300), new Duck("Donna", 490) };
}

void draw() {
    background("#f6f1e7");
    noStroke();
    fill("#7cc4f0");
    rect(0, 300, width, 100);               // the pond
    for (Animal a : zoo) {
        a.show();
        if (a instanceof Swimmer) ((Swimmer) a).swim();
    }
}

void mousePressed() {
    for (Animal a : zoo) {
        if (dist(mouseX, mouseY, a.x, a.y) < 60) a.talk();
    }
}

abstract class Animal {
    String name;
    double x, y = 200;
    int bubbleTimer = 0;

    Animal(String name, double x) {
        this.name = name;
        this.x = x;
    }

    abstract String sound();
    abstract String color();

    void talk() { bubbleTimer = 60; println(name + ": " + sound()); }

    void show() {
        noStroke();
        fill(color());
        circle(x, y, 90);                   // body
        fill(30);
        circle(x - 15, y - 10, 9);          // eyes
        circle(x + 15, y - 10, 9);
        fill(60);
        textAlign("center");
        text(name, x, y + 70);
        if (bubbleTimer > 0) {
            fill(255);
            rect(x - 50, y - 105, 100, 36, 10);
            fill("#2f5d8a");
            text(sound(), x, y - 82);
            bubbleTimer--;
        }
    }
}

class Dog extends Animal {
    Dog(String name, double x) { super(name, x); }
    String sound() { return "Woof!"; }
    String color() { return "#c8a27a"; }
}

class Cat extends Animal {
    Cat(String name, double x) { super(name, x); }
    String sound() { return "Meow!"; }
    String color() { return "#9a9a9a"; }
}

class Duck extends Animal implements Swimmer {
    Duck(String name, double x) { super(name, x); }
    String sound() { return "Quack!"; }
    String color() { return "#f2c94c"; }
    public void swim() { y = 270 + sin(frameCount * 0.05) * 6; }
}

// Try it: add a Fish that is a Swimmer, or a Cow.
