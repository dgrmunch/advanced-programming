// Lesson 5 · Saving objects to a CSV file, loading them back, and drawing a chart
// In the browser, Java has a small virtual disk: files are saved under /files/
import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;

class Employee {
    private String name;
    private double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public String getName() { return name; }
    public double getSalary() { return salary; }

    public String toCsv() { return name + "," + salary; }

    public static Employee fromCsv(String line) {
        String[] parts = line.split(",");
        return new Employee(parts[0], Double.parseDouble(parts[1]));
    }
}

public class Main {
    public static void main(String[] args) {
        Path path = Paths.get("/files/employees.csv");

        // 1. Save
        ArrayList<Employee> employees = new ArrayList<>();
        employees.add(new Employee("Pedro", 1500));
        employees.add(new Employee("Maria", 1800));
        employees.add(new Employee("Juan", 1700));
        employees.add(new Employee("Ana", 2100));

        try (BufferedWriter w = Files.newBufferedWriter(path)) {
            for (Employee e : employees) {
                w.write(e.toCsv());
                w.newLine();
            }
            System.out.println("Saved " + employees.size() + " employees to " + path);
        } catch (IOException e) {
            System.out.println("Error saving: " + e.getMessage());
        }

        // 2. Load (into a NEW list, to prove the data came from the file)
        ArrayList<Employee> loaded = new ArrayList<>();
        try (BufferedReader r = Files.newBufferedReader(path)) {
            String line;
            while ((line = r.readLine()) != null) {
                System.out.println("Read line: " + line);
                loaded.add(Employee.fromCsv(line));
            }
        } catch (IOException e) {
            System.out.println("Error loading: " + e.getMessage());
        }

        // 3. Draw a bar chart with the loaded objects
        World.background("white");
        World.text(30, 35, "Salaries loaded from employees.csv", "#333", 18);
        for (int i = 0; i < loaded.size(); i++) {
            Employee e = loaded.get(i);
            double h = e.getSalary() / 8;
            double x = 60 + i * 130;
            World.rect(x, 340 - h, 80, h, "#4c7bd9");
            World.text(x, 365, e.getName(), "#333", 14);
            World.text(x + 10, 330 - h, String.format("$%.0f", e.getSalary()), "#333", 13);
            World.sleep(300);
        }
        // Try it: add a line to the CSV by hand in the code and reload it.
    }
}
