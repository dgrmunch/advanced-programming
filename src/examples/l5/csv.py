# Lesson 5 · Saving objects to a CSV file and loading them back
# In the browser, Python has a small virtual disk where it can create files.

class Employee:
    def __init__(self, name, salary):
        self.name = name
        self.salary = salary

    def to_csv(self):
        return f"{self.name},{self.salary}"

    @staticmethod   # we call it when the object doesn't exist yet
    def from_csv(line):
        name, salary = line.strip().split(",")
        return Employee(name, float(salary))

loaded = []

def setup():
    size(600, 400)

    # 1. Save some objects, one per line
    employees = [Employee("Pedro", 1500), Employee("María", 1800),
                 Employee("Juan", 1700), Employee("Ana", 2100)]
    with open("employees.csv", "w") as f:
        for e in employees:
            f.write(e.to_csv() + "\n")
    print(f"Saved {len(employees)} employees")

    # 2. Load them into NEW objects (to prove they came from the file)
    with open("employees.csv") as f:
        for line in f:
            print("Read:", line.strip())
            loaded.append(Employee.from_csv(line))

def draw():
    background(255)
    fill(30)
    textSize(18)
    text("Salaries loaded from employees.csv", 30, 35)
    for i, e in enumerate(loaded):
        h = min(e.salary / 8, frameCount * 4)   # bars grow
        x = 60 + i * 130
        noStroke()
        fill("#4c7bd9")
        rect(x, 340 - h, 80, h)
        fill(30)
        textSize(14)
        textAlign("center")
        text(e.name, x + 40, 365)
        text(f"{round(e.salary)} EUR", x + 40, 330 - h)
        textAlign("left")
