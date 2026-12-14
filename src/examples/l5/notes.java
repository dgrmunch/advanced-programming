// Lesson 5 · Input from the keyboard, output to a file
// Type a note and press Enter: it is appended to /files/notes.txt
// and the whole file is read again and shown on screen.
import java.io.*;
import java.nio.file.*;
import java.util.List;
import java.util.ArrayList;

String typing = "";
List<String> notes = new ArrayList<>();
Path path = Paths.get("/files/notes.txt");

void setup() {
    size(600, 400);
    readNotes();
}

void draw() {
    background("#fffdf5");
    fill(30);
    textSize(16);
    text("Type a note and press Enter:", 30, 40);
    fill(255);
    stroke(200);
    rect(30, 55, 540, 40, 6);
    noStroke();
    fill(30);
    String cursor = (frameCount / 30) % 2 == 0 ? "|" : "";
    text(typing + cursor, 42, 81);

    fill("#2f5d8a");
    text("Contents of notes.txt (" + notes.size() + " lines):", 30, 135);
    fill(60);
    for (int i = 0; i < notes.size(); i++) {
        text((i + 1) + ". " + notes.get(i), 30, 165 + i * 24);
    }
}

void keyPressed() {
    if (key.equals("Enter")) {
        try (BufferedWriter w = Files.newBufferedWriter(path, StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {
            w.write(typing);
            w.newLine();
        } catch (IOException e) {
            println("Could not write: " + e.getMessage());
        }
        typing = "";
        readNotes();
    } else if (key.equals("Backspace")) {
        if (typing.length() > 0) typing = typing.substring(0, typing.length() - 1);
    } else if (key.length() == 1) {
        typing += key;
    }
}

void readNotes() {
    try {
        if (Files.exists(path)) notes = Files.readAllLines(path);
    } catch (IOException e) {
        println("Could not read: " + e.getMessage());
    }
}
