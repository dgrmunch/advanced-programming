// Lesson 4 · Exceptions you didn't plan for (unchecked)
// We try to color some cells of a 5x5 grid. Some positions don't exist...
// Instead of crashing, the program catches the exception and shows it.

public class Main {
    public static void main(String[] args) {
        World.background("#fafafa");
        String[][] grid = new String[5][5];
        int[][] attempts = { {0, 0}, {2, 3}, {4, 4}, {5, 1}, {1, -1}, {3, 2} };

        for (int[] pos : attempts) {
            try {
                grid[pos[0]][pos[1]] = "#e76f51";
                System.out.println("Painted (" + pos[0] + ", " + pos[1] + ")");
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Oops: " + e.getClass().getSimpleName() + " for (" + pos[0] + ", " + pos[1] + ")");
            }
        }

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                String color = grid[i][j] == null ? "#dde3ea" : grid[i][j];
                World.rect(150 + j * 60, 40 + i * 60, 56, 56, color);
            }
        }

        // Try it: remove the try/catch and see how the program crashes.
        // What happens with a NullPointerException? Try: String s = null; s.length();
    }
}
