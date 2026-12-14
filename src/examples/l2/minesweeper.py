# Lesson 2 · Two-dimensional arrays: a Minesweeper board
# The board is a list of lists where 1 = mine and 0 = empty.
# For each empty square we count the neighboring mines.
from world import *
import random

class Minesweeper:
    def __init__(self, rows, columns):
        self.rows = rows
        self.columns = columns
        self.board = [[1 if random.random() < 0.2 else 0 for _ in range(columns)]
                      for _ in range(rows)]

    def count_neighbors(self, i, j):
        count = 0
        for di in (-1, 0, 1):
            for dj in (-1, 0, 1):
                r, c = i + di, j + dj
                if 0 <= r < self.rows and 0 <= c < self.columns and self.board[r][c] == 1:
                    count += 1
        return count

    def draw(self):
        size = 40
        for i in range(self.rows):
            for j in range(self.columns):
                x, y = 50 + j * size, 30 + i * size
                if self.board[i][j] == 1:
                    rect(x, y, size - 2, size - 2, "#f2d7d5")
                    circle(x + size / 2 - 1, y + size / 2 - 1, 10, "black")
                else:
                    rect(x, y, size - 2, size - 2, "#dfe7ef")
                    n = self.count_neighbors(i, j)
                    if n > 0:
                        text(x + 14, y + 26, n, "#2f5d8a", 16)
                sleep(15)

background("white")
game = Minesweeper(8, 12)
game.draw()
# Try it: change the size of the board or the probability of a mine.
