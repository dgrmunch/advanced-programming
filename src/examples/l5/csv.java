// Lesson 5 · Saving objects to a CSV file and loading them back
// In the browser, Java has a small virtual disk: files are saved under /files/
import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;

ArrayList<Employee> loaded = new ArrayList<>();

void setup() {
    size(600, 400);
    Path path = Paths.get("/files/employees.csv");

    // 1. Save some objects, one per line
    ArrayList<Employee> employees = new ArrayList<>();
    employees.add(new Employee("Pedro", 1500));
    employees.add(new Employee("Maria", 1800));
    employees.add(new Employee("Juan", 1700));
    employees.add(new Employee("Ana", 2100));

    try (BufferedWriter writer = Files.newBufferedWriter(path)) {
        for (Employee e : employees) {
            writer.write(e.toCsv());
            writer.newLine();
        }
        println("Saved " + employees.size() + " employees");
    } catch (IOException e) {
        println("Error saving: " + e.getMessage());
    }

    // 2. Load them into NEW objects (to prove they came from the file)
    try (BufferedReader reader = Files.newBufferedReader(path)) {
        String line;
        while ((line = reader.readLine()) != null) {
            println("Read: " + line);
            loaded.add(Employee.fromCsv(line));
        }
    } catch (IOException e) {
        println("Error loading: " + e.getMessage());
    }
}

void draw() {
    background(255);
    fill(30);
    textSize(18);
    text("Salaries loaded from employees.csv", 30, 35);
    for (int i = 0; i < loaded.size(); i++) {
        Employee e = loaded.get(i);
        double h = min(e.getSalary() / 8, frameCount * 4);   // bars grow
        double x = 60 + i * 130;
        noStroke();
        fill("#4c7bd9");
        rect(x, 340 - h, 80, h);
        fill(30);
        textSize(14);
        textAlign("center");
        text(e.getName(), x + 40, 365);
        text(round(e.getSalary()) + " EUR", x + 40, 330 - h);
        textAlign("left");
    }
}

static class Employee {
    private String name;
    private double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    String getName() { return name; }
    double getSalary() { return salary; }

    String toCsv() { return name + "," + salary; }

    // static: we call it when the object doesn't exist yet
    static Employee fromCsv(String line) {
        String[] parts = line.split(",");
        return new Employee(parts[0], Double.parseDouble(parts[1]));
    }
}
