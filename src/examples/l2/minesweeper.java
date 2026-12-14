// Lesson 2 · Two-dimensional arrays: a Minesweeper board
// The board is an int[][] where 1 = mine and 0 = empty.
// For each empty square we count the neighboring mines.

class Minesweeper {
    private int[][] board;
    private int rows, columns;

    public Minesweeper(int rows, int columns) {
        this.rows = rows;
        this.columns = columns;
        this.board = new int[rows][columns];
        placeMines();
    }

    private void placeMines() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                board[i][j] = (Math.random() < 0.2) ? 1 : 0; // 20% chance of a mine
            }
        }
    }

    private int countNeighbors(int i, int j) {
        int count = 0;
        for (int di = -1; di <= 1; di++) {
            for (int dj = -1; dj <= 1; dj++) {
                int r = i + di, c = j + dj;
                if (r >= 0 && r < rows && c >= 0 && c < columns && board[r][c] == 1) count++;
            }
        }
        return count;
    }

    public void draw() {
        int size = 40;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                double x = 50 + j * size, y = 30 + i * size;
                if (board[i][j] == 1) {
                    World.rect(x, y, size - 2, size - 2, "#f2d7d5");
                    World.circle(x + size / 2 - 1, y + size / 2 - 1, 10, "black");
                } else {
                    World.rect(x, y, size - 2, size - 2, "#dfe7ef");
                    int n = countNeighbors(i, j);
                    if (n > 0) World.text(x + 14, y + 26, n, "#2f5d8a", 16);
                }
                World.sleep(15);
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {
        World.background("white");
        Minesweeper game = new Minesweeper(8, 12);
        game.draw();
        // Try it: change the size of the board or the probability of a mine.
    }
}
