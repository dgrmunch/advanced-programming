# Lesson 5 · Formatted output: the same data on the console and on the canvas
from world import *

products = ["Laptop", "Mouse", "Monitor", "Keyboard"]
prices = [899.99, 19.5, 249.0, 45.25]
units = [2, 10, 3, 5]

header = f"{'Product':<10} {'Price':>10} {'Units':>6} {'Total':>10}"
print(header)
background("#fdfdfb")
text(40, 50, header, "#2f5d8a", 16)

grand_total = 0
for i, (p, price, u) in enumerate(zip(products, prices, units)):
    total = price * u
    grand_total += total
    row = f"{p:<10} {price:>10.2f} {u:>6d} {total:>10.2f}"
    print(row)
    text(40, 90 + i * 34, row, "#333", 16)
    sleep(300)

last = f"{'TOTAL':<10} {grand_total:>29.2f}"
print(last)
y = 90 + len(products) * 34
line(40, y - 20, 560, y - 20, "#999")
text(40, y + 10, last, "#d64545", 16)
