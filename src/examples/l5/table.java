// Lesson 5 · Formatted output: the same data on the console (printf) and on the canvas
public class Main {
    public static void main(String[] args) {
        String[] products = { "Laptop", "Mouse", "Monitor", "Keyboard" };
        double[] prices = { 899.99, 19.5, 249.0, 45.25 };
        int[] units = { 2, 10, 3, 5 };

        System.out.printf("%-10s %10s %6s %10s%n", "Product", "Price", "Units", "Total");
        World.background("#fdfdfb");
        World.text(40, 50, String.format("%-10s %10s %6s %10s", "Product", "Price", "Units", "Total"), "#2f5d8a", 16);

        double grandTotal = 0;
        for (int i = 0; i < products.length; i++) {
            double total = prices[i] * units[i];
            grandTotal += total;
            String row = String.format("%-10s %10.2f %6d %10.2f", products[i], prices[i], units[i], total);
            System.out.println(row);
            World.text(40, 90 + i * 34, row, "#333", 16);
            World.sleep(300);
        }
        String last = String.format("%-10s %29.2f", "TOTAL", grandTotal);
        System.out.println(last);
        World.line(40, 90 + products.length * 34 - 20, 560, 90 + products.length * 34 - 20, "#999");
        World.text(40, 100 + products.length * 34, last, "#d64545", 16);
    }
}
