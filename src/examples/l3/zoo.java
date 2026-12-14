// Lesson 3 · A polymorphic zoo: same message, different answers
// Interfaces add capabilities ("can swim") on top of the "is a" hierarchy.

interface Swimmer {
    void swim();
}

abstract class Animal {
    protected String name;
    protected double x, y;

    public Animal(String name, double x, double y) {
        this.name = name;
        this.x = x;
        this.y = y;
    }

    public abstract String emoji();
    public abstract String sound();

    public void draw() {
        World.text(x, y, emoji(), "black", 60);
        World.text(x, y + 30, name, "#333", 14);
    }

    public void makeSound() {
        World.rect(x - 5, y - 110, 120, 36, "white");
        World.text(x + 5, y - 85, sound(), "#2f5d8a", 18);
    }
}

class Dog extends Animal {
    public Dog(String name, double x, double y) { super(name, x, y); }
    public String emoji() { return "\uD83D\uDC36"; }
    public String sound() { return "Woof!"; }
}

class Cat extends Animal {
    public Cat(String name, double x, double y) { super(name, x, y); }
    public String emoji() { return "\uD83D\uDC31"; }
    public String sound() { return "Meow!"; }
}

class Duck extends Animal implements Swimmer {
    public Duck(String name, double x, double y) { super(name, x, y); }
    public String emoji() { return "\uD83E\uDD86"; }
    public String sound() { return "Quack!"; }
    public void swim() {
        World.rect(x - 20, y + 40, 110, 14, "#7cc4f0");
        World.text(x, y + 75, name + " swims", "#1d6fa5", 13);
    }
}

public class Main {
    public static void main(String[] args) {
        World.background("#f6f1e7");
        Animal[] zoo = { new Dog("Toby", 40, 250), new Cat("Luna", 220, 250), new Duck("Donna", 400, 250) };

        for (Animal a : zoo) a.draw();
        World.sleep(500);

        for (Animal a : zoo) {
            a.makeSound();              // late binding: each object decides how to answer
            if (a instanceof Swimmer) ((Swimmer) a).swim();
            World.sleep(700);
        }
        // Try it: add a Fish (only Swimmer?) or a Cow.
    }
}
