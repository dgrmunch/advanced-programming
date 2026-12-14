# Lesson 4 · An exception you didn't plan for
# Move the mouse over the grid: we paint grid[row][col].
# Outside the grid, Python raises an IndexError. We catch it, so the program doesn't crash.
# (Careful: in Python, -1 is a valid index! It means "the last one". Try the top-left corner.)

grid = [[None] * 5 for _ in range(5)]
status = ""

def setup():
    size(600, 400)

def draw():
    global status
    background("#fafafa")
    col = floor((mouseX - 150) / 60)
    row = floor((mouseY - 40) / 60)

    try:
        grid[row][col] = "#e76f51"
        status = f"Painted grid[{row}][{col}]"
    except IndexError as e:
        status = f"Caught: {type(e).__name__} ({row}, {col})"

    noStroke()
    for i in range(5):
        for j in range(5):
            fill(grid[i][j] or "#dde3ea")
            rect(150 + j * 60, 40 + i * 60, 56, 56, 6)
    fill("#d64545" if status.startswith("Caught") else "#333")
    textSize(15)
    text(status, 150, 365)

# Try it: remove the try/except and see what happens when the mouse leaves the grid.
