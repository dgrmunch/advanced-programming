# Advanced Programming · Live playground

Course website for **Advanced Programming** by **Diego Gonzalez-Rodriguez, Ph.D.** (Universidad Camilo José Cela): seven lessons, each with a live, visual playground where students write **Java** or **Python** in the browser and see the objects they create come alive on a canvas.

The playground follows the p5.js / Processing style, designed for beginners: students write `setup()` and `draw()` plus their own classes, with no boilerplate (`public static void main` is not needed).

**Live site:** https://dgrmunch.github.io/advanced-programming/

## Lessons

1. Introduction to object-oriented programming
2. Classes, objects and methods
3. Inheritance and polymorphism
4. Exceptions handling
5. Input/output
6. Unit testing
7. Code re-factoring

The PDFs of every lesson are in [`lessons/`](lessons/).

## How it works

- **Java** is compiled and run entirely in the browser with [CheerpJ](https://labs.leaningtech.com/cheerpj), using the standard `javac` from `tools.jar` (Java 8). Nothing is sent to a server.
- **Python** runs in the browser with [Pyodide](https://pyodide.org).
- The canvas is [p5.js](https://p5js.org). Both languages share the same p5-style API (`size`, `background`, `fill`, `circle`, `rect`, `text`, `mouseX`, `frameCount`, `mousePressed()`, `keyPressed()`…).
- Java code is wrapped as the body of `public class Main extends Playground` (see `runtime/Playground.java`), compiled with `javac` in the browser, and its `draw()` is called once per frame from JavaScript. Drawing calls are buffered and sent to p5.js each frame.
- Python code runs with the functions of `runtime/playground.py` available as globals.

## Editing the examples

- Example code lives in `src/examples/l<lesson>/<id>.java` and `<id>.py`.
- Lesson titles, descriptions and the list of examples live in `src/manifest.json`.
- The drawing runtime lives in `runtime/Playground.java` and `runtime/playground.py`.
- After changing any of them, run `python3 src/build.py` to regenerate `examples.js`, then commit.

## Credits

- `tools.jar` (OpenJDK 8 compiler, GPLv2 with Classpath Exception) comes from Leaning Technologies' [JavaFiddle](https://github.com/leaningtech/javafiddle) (Apache-2.0).
- CheerpJ is © Leaning Technologies; check its [licensing terms](https://cheerpj.com/licensing/) for your use case.
