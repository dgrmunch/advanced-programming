// Lesson 4 · An exception you didn't plan for
// Move the mouse over the grid: we paint grid[row][col].
// Outside the grid, the index doesn't exist and Java throws ArrayIndexOutOfBoundsException.
// We catch it, so the program doesn't crash.

String[][] grid = new String[5][5];
String status = "";

void setup() {
    size(600, 400);
}

void draw() {
    background("#fafafa");
    int col = floor((mouseX - 150) / 60);
    int row = floor((mouseY - 40) / 60);

    try {
        grid[row][col] = "#e76f51";
        status = "Painted grid[" + row + "][" + col + "]";
    } catch (ArrayIndexOutOfBoundsException e) {
        status = "Caught: " + e.getClass().getSimpleName() + " (" + row + ", " + col + ")";
    }

    noStroke();
    for (int i = 0; i < 5; i++) {
        for (int j = 0; j < 5; j++) {
            fill(grid[i][j] == null ? "#dde3ea" : grid[i][j]);
            rect(150 + j * 60, 40 + i * 60, 56, 56, 6);
        }
    }
    fill(status.startsWith("Caught") ? "#d64545" : "#333");
    textSize(15);
    text(status, 150, 365);
}

// Try it: remove the try/catch and see what happens when the mouse leaves the grid.
