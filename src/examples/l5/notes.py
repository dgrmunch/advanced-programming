# Lesson 5 · Input from the keyboard, output to a file
# Type a note and press Enter: it is appended to notes.txt
# and the whole file is read again and shown on screen.
import os

typing = ""
notes = []

def read_notes():
    global notes
    if os.path.exists("notes.txt"):
        with open("notes.txt") as f:
            notes = [line.rstrip("\n") for line in f]

def setup():
    size(600, 400)
    read_notes()

def draw():
    background("#fffdf5")
    fill(30)
    textSize(16)
    text("Type a note and press Enter:", 30, 40)
    fill(255)
    stroke(200)
    rect(30, 55, 540, 40, 6)
    noStroke()
    fill(30)
    cursor = "|" if (frameCount // 30) % 2 == 0 else ""
    text(typing + cursor, 42, 81)

    fill("#2f5d8a")
    text(f"Contents of notes.txt ({len(notes)} lines):", 30, 135)
    fill(60)
    for i, note in enumerate(notes):
        text(f"{i + 1}. {note}", 30, 165 + i * 24)

def keyPressed():
    global typing
    if key == "Enter":
        with open("notes.txt", "a") as f:
            f.write(typing + "\n")
        typing = ""
        read_notes()
    elif key == "Backspace":
        typing = typing[:-1]
    elif len(key) == 1:
        typing += key
