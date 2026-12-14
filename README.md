# Advanced Programming · Live playground

Course website for **Advanced Programming** (Prof. Diego González): seven lessons, each with a live, visual playground where students write **Java** or **Python** in the browser and see the objects they create appear on a canvas.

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
- Programs draw on the canvas through a tiny API (`World` in Java, `world` in Python). Each call prints a line such as `@@W circle|100|200|30|red`, which the page turns into a drawing. `sleep(ms)` adds a pause, so animations are played back frame by frame.

## Editing the examples

- Example code lives in `src/examples/l<lesson>/<id>.java` and `<id>.py`.
- Lesson titles, descriptions and the list of examples live in `src/manifest.json`.
- The drawing runtime lives in `runtime/World.java` and `runtime/world.py`.
- After changing any of them, run `python3 src/build.py` to regenerate `examples.js`, then commit.

## Credits

- `tools.jar` (OpenJDK 8 compiler, GPLv2 with Classpath Exception) comes from Leaning Technologies' [JavaFiddle](https://github.com/leaningtech/javafiddle) (Apache-2.0).
- CheerpJ is © Leaning Technologies; check its [licensing terms](https://cheerpj.com/licensing/) for your use case.
