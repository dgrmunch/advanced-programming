# Lesson 5 · Saving objects to a CSV file, loading them back, and drawing a chart
# In the browser, Python has a small virtual disk where it can create files.
from world import *

class Employee:
    def __init__(self, name, salary):
        self.name = name
        self.salary = salary

    def to_csv(self):
        return f"{self.name},{self.salary}"

    @staticmethod
    def from_csv(line):
        name, salary = line.strip().split(",")
        return Employee(name, float(salary))

# 1. Save
employees = [Employee("Pedro", 1500), Employee("María", 1800),
             Employee("Juan", 1700), Employee("Ana", 2100)]
with open("employees.csv", "w") as f:
    for e in employees:
        f.write(e.to_csv() + "\n")
print(f"Saved {len(employees)} employees to employees.csv")

# 2. Load (into a NEW list, to prove the data came from the file)
loaded = []
with open("employees.csv") as f:
    for line in f:
        print("Read line:", line.strip())
        loaded.append(Employee.from_csv(line))

# 3. Draw a bar chart with the loaded objects
background("white")
text(30, 35, "Salaries loaded from employees.csv", "#333", 18)
for i, e in enumerate(loaded):
    h = e.salary / 8
    x = 60 + i * 130
    rect(x, 340 - h, 80, h, "#4c7bd9")
    text(x, 365, e.name, "#333", 14)
    text(x + 10, 330 - h, f"${e.salary:.0f}", "#333", 13)
    sleep(300)
# Try it: add a line to the CSV by hand in the code and reload it.
