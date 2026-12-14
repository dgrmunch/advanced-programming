// Lesson 2 · Two-dimensional arrays: Minesweeper
// The board is an int[][]: 1 = mine, 0 = empty. Click a square to open it.

int rows = 8, columns = 12, size = 40;
int[][] board = new int[rows][columns];
boolean[][] open = new boolean[rows][columns];
boolean gameOver = false;

void setup() {
    size(columns * size + 60, rows * size + 80);
    for (int i = 0; i < rows; i++) {
        for (int j = 0; j < columns; j++) {
            board[i][j] = (random(1) < 0.15) ? 1 : 0;   // 15% chance of a mine
        }
    }
}

void draw() {
    background(255);
    for (int i = 0; i < rows; i++) {
        for (int j = 0; j < columns; j++) {
            double x = 30 + j * size, y = 50 + i * size;
            noStroke();
            if (!open[i][j]) {
                fill("#9fb3c8");
                rect(x, y, size - 2, size - 2, 4);
            } else if (board[i][j] == 1) {
                fill("#f2d7d5");
                rect(x, y, size - 2, size - 2, 4);
                fill(0);
                circle(x + size / 2 - 1, y + size / 2 - 1, 18);
            } else {
                fill("#eef2f6");
                rect(x, y, size - 2, size - 2, 4);
                int n = countNeighbors(i, j);
                if (n > 0) {
                    fill("#2f5d8a");
                    textAlign("center");
                    textSize(18);
                    text(n, x + size / 2, y + 26);
                }
            }
        }
    }
    fill(gameOver ? "#d64545" : "#333");
    textAlign("left");
    textSize(18);
    text(gameOver ? "BOOM! Press Run to play again." : "Click a square", 30, 32);
}

void mousePressed() {
    int j = floor((mouseX - 30) / size);
    int i = floor((mouseY - 50) / size);
    if (!gameOver && i >= 0 && i < rows && j >= 0 && j < columns) {
        open[i][j] = true;
        if (board[i][j] == 1) gameOver = true;
    }
}

int countNeighbors(int i, int j) {
    int count = 0;
    for (int di = -1; di <= 1; di++) {
        for (int dj = -1; dj <= 1; dj++) {
            int r = i + di, c = j + dj;
            if (r >= 0 && r < rows && c >= 0 && c < columns && board[r][c] == 1) count++;
        }
    }
    return count;
}
