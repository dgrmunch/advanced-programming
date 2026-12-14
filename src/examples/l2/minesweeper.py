# Lesson 2 · Two-dimensional lists: Minesweeper
# The board is a list of lists: 1 = mine, 0 = empty. Click a square to open it.

rows, columns, cell = 8, 12, 40
board = [[0] * columns for _ in range(rows)]
opened = [[False] * columns for _ in range(rows)]
game_over = False

def setup():
    size(columns * cell + 60, rows * cell + 80)
    for i in range(rows):
        for j in range(columns):
            board[i][j] = 1 if random(1) < 0.15 else 0   # 15% chance of a mine

def count_neighbors(i, j):
    count = 0
    for di in (-1, 0, 1):
        for dj in (-1, 0, 1):
            r, c = i + di, j + dj
            if 0 <= r < rows and 0 <= c < columns and board[r][c] == 1:
                count += 1
    return count

def draw():
    background(255)
    for i in range(rows):
        for j in range(columns):
            x, y = 30 + j * cell, 50 + i * cell
            noStroke()
            if not opened[i][j]:
                fill("#9fb3c8")
                rect(x, y, cell - 2, cell - 2, 4)
            elif board[i][j] == 1:
                fill("#f2d7d5")
                rect(x, y, cell - 2, cell - 2, 4)
                fill(0)
                circle(x + cell / 2 - 1, y + cell / 2 - 1, 18)
            else:
                fill("#eef2f6")
                rect(x, y, cell - 2, cell - 2, 4)
                n = count_neighbors(i, j)
                if n > 0:
                    fill("#2f5d8a")
                    textAlign("center")
                    textSize(18)
                    text(n, x + cell / 2, y + 26)
    fill("#d64545" if game_over else "#333")
    textAlign("left")
    textSize(18)
    text("BOOM! Press Run to play again." if game_over else "Click a square", 30, 32)

def mousePressed():
    global game_over
    j = floor((mouseX - 30) / cell)
    i = floor((mouseY - 50) / cell)
    if not game_over and 0 <= i < rows and 0 <= j < columns:
        opened[i][j] = True
        if board[i][j] == 1:
            game_over = True
