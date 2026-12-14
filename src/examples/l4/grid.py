# Lesson 4 · Exceptions you didn't plan for
# We try to color some cells of a 5x5 grid. Some positions don't exist...
# Instead of crashing, the program catches the exception and shows it.
# (Careful: in Python, a negative index like -1 is valid! It means "the last one".)
from world import *

background("#fafafa")
grid = [[None] * 5 for _ in range(5)]
attempts = [(0, 0), (2, 3), (4, 4), (5, 1), (1, -1), (3, 2), (1, 9)]

for r, c in attempts:
    try:
        grid[r][c] = "#e76f51"
        print(f"Painted ({r}, {c})")
    except IndexError as e:
        print(f"Oops: {type(e).__name__} for ({r}, {c})")

for i in range(5):
    for j in range(5):
        rect(150 + j * 60, 40 + i * 60, 56, 56, grid[i][j] or "#dde3ea")

# Try it: remove the try/except and see how the program crashes.
