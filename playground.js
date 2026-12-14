/* Advanced Programming · Live playground (p5 style)
 * Students write setup() / draw() and their own classes, as in p5.js / Processing.
 * Java: wrapped into "public class Main extends Playground { ... }", compiled with javac
 *       inside the browser (CheerpJ) and called once per frame from JavaScript.
 * Python: run with Pyodide; the p5 functions are available as globals.
 * The canvas is a real p5.js canvas.
 */
(function () {
  "use strict";

  const LESSONS = window.LESSONS;
  const RUNTIME = window.RUNTIME;
  const PYODIDE_URL = "https://cdn.jsdelivr.net/pyodide/v0.26.4/full/";
  const CHEERPJ_URL = "https://cjrtnc.leaningtech.com/5.0/loader.js";

  const $ = (id) => document.getElementById(id);
  const store = {
    get(k) { try { return localStorage.getItem(k); } catch (e) { return null; } },
    set(k, v) { try { localStorage.setItem(k, v); } catch (e) {} },
    del(k) { try { localStorage.removeItem(k); } catch (e) {} },
  };

  // ================================================================ state
  let lessonIdx = 0, exampleIdx = 0;
  let lang = store.get("ap:lang") || "java";
  let loadingCode = false;
  let sketch = null;          // the running sketch: { frame(), event(type), looping }
  let runToken = 0;

  // ================================================================ editor
  const editor = CodeMirror($("editor"), {
    lineNumbers: true, indentUnit: 4, tabSize: 4, indentWithTabs: false,
    matchBrackets: true, autoCloseBrackets: true,
    extraKeys: {
      "Ctrl-Enter": () => run(), "Cmd-Enter": () => run(),
      Tab: (cm) => cm.somethingSelected() ? cm.indentSelection("add") : cm.replaceSelection("    ", "end"),
    },
  });
  editor.on("change", () => { if (!loadingCode) store.set(key(), editor.getValue()); });

  const lesson = () => LESSONS[lessonIdx];
  const example = () => lesson().examples[exampleIdx];
  const key = () => `ap2:l${lesson().n}:${example().id}:${lang}`;

  // ================================================================ UI
  function renderLessons() {
    const nav = $("lessons");
    nav.innerHTML = "";
    LESSONS.forEach((L, i) => {
      const b = document.createElement("button");
      b.innerHTML = `<b>${L.n}</b>`;
      b.appendChild(document.createTextNode(L.title));
      b.className = i === lessonIdx ? "active" : "";
      b.onclick = () => select(i, 0);
      nav.appendChild(b);
    });
  }

  function renderLesson() {
    const L = lesson();
    $("lesson-title").innerHTML = `<span>Lesson ${L.n}.</span> `;
    $("lesson-title").appendChild(document.createTextNode(L.title));
    $("lesson-summary").textContent = L.summary;
    $("lesson-pdf").href = L.pdf;
    const box = $("examples");
    box.innerHTML = "";
    L.examples.forEach((ex, i) => {
      const b = document.createElement("button");
      b.className = "ex" + (i === exampleIdx ? " active" : "");
      b.innerHTML = "<strong></strong><span></span>";
      b.querySelector("strong").textContent = ex.title;
      b.querySelector("span").textContent = ex.desc;
      b.onclick = () => select(lessonIdx, i);
      box.appendChild(b);
    });
  }

  function renderLang() {
    const ex = example();
    if (!ex[lang]) lang = ex.java ? "java" : "python";
    document.querySelectorAll("#lang button").forEach((b) => {
      b.classList.toggle("active", b.dataset.lang === lang);
      b.disabled = !ex[b.dataset.lang];
    });
    loadingCode = true;
    editor.setOption("mode", lang === "java" ? "text/x-java" : "python");
    editor.setValue(store.get(key()) || ex[lang]);
    editor.clearHistory();
    loadingCode = false;
  }

  function updateHash() { history.replaceState(null, "", `#l${lesson().n}-${example().id}-${lang}`); }

  function select(li, ei, fromHash) {
    stop();
    lessonIdx = li; exampleIdx = ei;
    renderLessons(); renderLesson(); renderLang();
    if (!fromHash) updateHash();
    canvasReset();
    term.clear();
    term.sys(`Lesson ${lesson().n} · ${example().title}. Press ▶ Run.`);
    setStatus("Ready");
  }

  document.querySelectorAll("#lang button").forEach((b) => {
    b.onclick = () => {
      if (b.disabled) return;
      stop();
      lang = b.dataset.lang; store.set("ap:lang", lang);
      renderLang(); updateHash();
    };
  });
  $("reset").onclick = () => {
    if (editor.getValue() !== example()[lang] && !window.confirm("Discard your changes and restore the original example?")) return;
    store.del(key()); renderLang();
  };
  $("run").onclick = () => run();
  $("stop").onclick = () => { stop(); setStatus("Stopped"); };
  $("clear-console").onclick = () => term.clear();

  // ================================================================ console
  const term = {
    el: $("term"),
    clear() { this.el.innerHTML = ""; },
    write(text, cls) {
      const span = document.createElement("span");
      if (cls) span.className = cls;
      span.textContent = text + "\n";
      this.el.appendChild(span);
      if (this.el.childNodes.length > 500) this.el.removeChild(this.el.firstChild);
      this.el.scrollTop = this.el.scrollHeight;
    },
    out(t) { this.write(t); }, err(t) { this.write(t, "err"); }, sys(t) { this.write(t, "sys"); },
  };
  function setStatus(text, state) {
    $("status").textContent = text;
    $("dot").className = "dot" + (state ? " " + state : "");
  }

  // ================================================================ p5 canvas
  let P = null;                       // the p5 instance
  const input = { pmx: 0, pmy: 0 };
  let canvasFocused = false;
  new p5((p) => {
    p.setup = () => {
      p.createCanvas(600, 400);
      p.pixelDensity(Math.min(2, window.devicePixelRatio || 1));
      p.noLoop();
      P = p;
      canvasReset();
    };
    const inside = () => p.mouseX >= 0 && p.mouseY >= 0 && p.mouseX <= p.width && p.mouseY <= p.height;
    // events are queued and handled by the animation loop, one at a time
    // (the browser JVM can only run one call into the sketch at once)
    const queueEvent = (type) => sketch.events.push({ type, x: p.mouseX, y: p.mouseY, key: String(p.key || "") });
    p.mousePressed = () => { if (sketch && inside()) queueEvent("mousePressed"); };
    p.mouseReleased = () => { if (sketch && inside()) queueEvent("mouseReleased"); };
    p.keyPressed = () => {
      if (!sketch || !canvasFocused) return;
      queueEvent("keyPressed");
      return false;
    };
  }, $("stage"));

  // the keyboard goes to the sketch only after clicking on the canvas (typing in the editor stays safe)
  document.addEventListener("mousedown", (e) => {
    canvasFocused = $("stage").contains(e.target);
    $("stage").classList.toggle("focused", canvasFocused);
  });

  function canvasReset() {
    if (!P) return;
    P.resizeCanvas(600, 400);
    P.resetMatrix();
    P.fill(255); P.stroke(0); P.strokeWeight(1);
    P.textSize(16); P.textFont("Inter"); P.textAlign(P.LEFT, P.BASELINE);
    P.rectMode(P.CORNER); P.ellipseMode(P.CENTER); P.angleMode(P.RADIANS);
    P.background(255);
  }
  function textAlign(a) {
    const m = { left: P.LEFT, center: P.CENTER, right: P.RIGHT };
    P.textAlign(m[String(a).toLowerCase()] || P.LEFT, P.BASELINE);
  }
  function resize(w, h) {
    w = Math.max(50, Math.min(1600, +w || 600)); h = Math.max(50, Math.min(1200, +h || 400));
    if (w !== P.width || h !== P.height) P.resizeCanvas(w, h);
  }

  // Helpers used by the Python runtime (playground.py)
  window._apResize = (w, h) => resize(w, h);
  window._apTextAlign = (a) => textAlign(a);
  window._apNoLoop = () => { if (sketch) sketch.looping = false; else pendingNoLoop = true; };
  window._apLoop = () => { if (sketch) sketch.looping = true; };
  let pendingNoLoop = false;

  // ================================================================ animation loop
  let fps = 60;
  function startLoop(sk) {
    sketch = sk;
    sk.events = [];
    if (pendingNoLoop) { sk.looping = false; pendingNoLoop = false; }
    let frame = 0, last = 0, busy = false;
    const token = runToken;
    setStatus("Running", "ok");
    const tick = async (t) => {
      if (token !== runToken) return;
      requestAnimationFrame(tick);
      if (busy) return;
      busy = true;
      try {
        while (sk.events.length && token === runToken) await sk.event(sk.events.shift());
        if (sk.looping && t - last >= 1000 / fps - 2 && token === runToken) {
          last = t;
          frame++;
          P.resetMatrix();
          await sk.frame(frame);
          input.pmx = P.mouseX; input.pmy = P.mouseY;
        }
      } catch (e) {
        fail(e);
      }
      busy = false;
    };
    requestAnimationFrame(tick);
  }
  function stop() {
    runToken++;
    sketch = null;
    pendingNoLoop = false;
    $("run").disabled = false;
  }
  function fail(e) {
    term.err(typeof e === "string" ? e : String(e && e.message ? e.message : e));
    stop();
    setStatus("Stopped with an error", "bad");
  }

  // ================================================================ Python (Pyodide)
  let pyodidePromise = null;
  function loadScript(src) {
    return new Promise((res, rej) => {
      const s = document.createElement("script");
      s.src = src; s.onload = res; s.onerror = () => rej(new Error("Could not load " + src));
      document.head.appendChild(s);
    });
  }
  function getPyodide() {
    if (!pyodidePromise) {
      pyodidePromise = (async () => {
        await loadScript(PYODIDE_URL + "pyodide.js");
        const py = await loadPyodide({ indexURL: PYODIDE_URL });
        py.FS.writeFile("/home/pyodide/playground.py", RUNTIME.python);
        py.setStdout({ batched: (l) => term.out(l) });
        py.setStderr({ batched: (l) => term.out(l) });
        return py;
      })();
      pyodidePromise.catch(() => { pyodidePromise = null; });
    }
    return pyodidePromise;
  }
  function pyError(e) {
    const lines = String(e && e.message ? e.message : e).split("\n");
    const start = lines.findIndex((l) => l.includes('File "main.py"'));
    const kept = start >= 0 ? ["Traceback (most recent call last):"].concat(lines.slice(start)) : lines;
    return kept.join("\n").trim();
  }

  async function runPython(code, token) {
    setStatus("Loading Python…", "busy");
    const py = await getPyodide();
    if (token !== runToken) return;
    py.runPython("import sys\nsys.modules.pop('playground', None)");
    const g = py.globals.get("dict")();
    g.set("__name__", "__main__");
    window._apP5 = P;
    const setInputs = (frame) => {
      g.set("width", P.width); g.set("height", P.height);
      g.set("mouseX", P.mouseX); g.set("mouseY", P.mouseY);
      g.set("pmouseX", input.pmx); g.set("pmouseY", input.pmy);
      g.set("mouseIsPressed", !!P.mouseIsPressed); g.set("key", String(P.key || ""));
      if (frame !== undefined) g.set("frameCount", frame);
    };
    py.runPython("from playground import *", { globals: g });
    g.set("frameCount", 0);
    setInputs();
    const sk = { looping: true };
    const call = (name) => {
      const f = g.get(name);
      if (f) { try { f(); } finally { if (f.destroy) f.destroy(); } }
    };
    try {
      await py.runPythonAsync(code, { globals: g, filename: "main.py" });
      call("setup");
    } catch (e) { fail(pyError(e)); return; }
    if (token !== runToken) return;
    sk.frame = (frame) => {
      setInputs(frame);
      try { call("draw"); } catch (e) { throw pyError(e); }
    };
    sk.event = (ev) => {
      setInputs();
      g.set("mouseX", ev.x); g.set("mouseY", ev.y); g.set("key", ev.key);
      if (ev.type === "mousePressed") g.set("mouseIsPressed", true);
      try { call(ev.type); } catch (e) { throw pyError(e); }
    };
    if (!g.has("draw")) sk.looping = false;
    startLoop(sk);
  }

  // ================================================================ Java (CheerpJ)
  let cheerpjPromise = null, javaRun = 0, javaLib = null;
  function getCheerpJ() {
    if (!cheerpjPromise) {
      cheerpjPromise = (async () => {
        await loadScript(CHEERPJ_URL);
        await cheerpjInit({ status: "none" });
        return true;
      })();
      cheerpjPromise.catch(() => { cheerpjPromise = null; });
    }
    return cheerpjPromise;
  }

  // CheerpJ prints System.out / System.err into <pre id="console">; we forward it line by line.
  const cjConsole = $("console");
  let cjOffset = 0, cjPartial = "", cjSink = (l) => term.out(l);
  new MutationObserver(() => {
    const all = cjConsole.textContent;
    if (all.length < cjOffset) cjOffset = 0;
    const chunk = all.slice(cjOffset);
    cjOffset = all.length;
    const lines = (cjPartial + chunk).split("\n");
    cjPartial = lines.pop();
    lines.forEach((l) => cjSink(l.replace(/\r$/, "")));
  }).observe(cjConsole, { childList: true, subtree: true, characterData: true });
  const settle = () => new Promise((r) => setTimeout(r, 80));

  function toolsJarPath() {
    return "/app" + decodeURIComponent(new URL("tools.jar", window.location.href).pathname);
  }

  // Processing style: the student's code becomes the body of a class. Imports move to the top,
  // on the same line, so that error line numbers match the editor.
  function wrapJava(code) {
    const imports = [];
    const lines = code.split("\n").map((l) => {
      if (/^\s*import\s+[\w.*]+\s*;\s*$/.test(l)) { imports.push(l.trim()); return ""; }
      return l;
    });
    return imports.join(" ") + " public class Main extends Playground { " + lines.join("\n") + "\n}\n";
  }

  function runOps(str, sk) {
    if (!str) return;
    const ops = String(str).split("\u001e");
    for (const raw of ops) {
      if (!raw) continue;
      const a = raw.split("\u001f");
      const op = a.shift();
      const nums = () => a.map(Number);
      switch (op) {
        case "size": resize(+a[0], +a[1]); break;
        case "background": case "fill": case "stroke":
          if (a.length === 1 && isNaN(+a[0])) P[op](a[0]); else P[op](...nums());
          break;
        case "noFill": case "noStroke": case "push": case "pop": P[op](); break;
        case "strokeWeight": case "circle": case "ellipse": case "rect": case "square": case "line": case "point":
        case "triangle": case "quad": case "arc": case "translate": case "rotate": case "scale": case "textSize":
          P[op](...nums()); break;
        case "text": P.text(a[0], +a[1], +a[2]); break;
        case "textAlign": textAlign(a[0]); break;
        case "frameRate": fps = Math.max(1, Math.min(60, +a[0])); break;
        case "stop": sk.looping = false; break;
        case "error": throw a.join(" ");
      }
    }
  }

  function cleanJavacLine(l) {
    return l.replace(/^\/str\/Main\.java:(\d+):/, "Line $1:").replace(/\/str\/Main\.java/g, "your code");
  }

  async function runJava(code, token) {
    setStatus("Loading Java (the first time takes a while)…", "busy");
    await getCheerpJ();
    if (token !== runToken) return;
    // every run gets its own package (run1, run2…) so the browser JVM never reuses old classes
    const n = ++javaRun;
    const pkg = `run${Date.now().toString(36)}${n}`;
    const out = "/files/";
    const enc = new TextEncoder();
    cheerpjAddStringFile("/str/Main.java", enc.encode(`package ${pkg}; ` + wrapJava(code)));
    cheerpjAddStringFile("/str/Playground.java", enc.encode(`package ${pkg}; ` + RUNTIME.java));

    const compileLog = [];
    cjSink = (l) => compileLog.push(l);
    setStatus("Compiling…", "busy");
    const status = await cheerpjRunMain("com.sun.tools.javac.Main", toolsJarPath() + ":" + out,
      "/str/Main.java", "/str/Playground.java", "-d", out, "-encoding", "UTF-8", "-nowarn");
    await settle();
    cjSink = (l) => term.out(l);
    if (token !== runToken) return;
    if (status !== 0) {
      term.err("Your code doesn't compile yet:");
      compileLog.filter((l) => l.trim()).forEach((l) => term.err(cleanJavacLine(l)));
      setStatus("Compilation error", "bad");
      return;
    }

    setStatus("Starting…", "busy");
    // CheerpJ allows only one library thread per page: open it once on /files/ and reuse it.
    // Each run uses a new package name, so its classes are always loaded fresh.
    if (!javaLib) javaLib = cheerpjRunLibrary(out);
    const lib = await javaLib;
    const Main = await lib[pkg].Main;
    const obj = await new Main();
    const sk = { looping: true };
    try {
      runOps(await obj._setup(), sk);
    } catch (e) { await settle(); fail(e); return; }
    if (token !== runToken) return;
    sk.frame = async (frame) => {
      const ops = await obj._frame(P.mouseX, P.mouseY, input.pmx, input.pmy, !!P.mouseIsPressed, frame);
      runOps(ops, sk);
    };
    sk.event = async (ev) => {
      runOps(await obj._event(ev.type, ev.x, ev.y, ev.key), sk);
    };
    if (!/\bvoid\s+draw\s*\(/.test(code)) sk.looping = false;
    startLoop(sk);
  }

  // ================================================================ run
  async function run() {
    stop();
    const token = runToken;
    $("run").disabled = true;
    fps = 60;
    canvasReset();
    term.clear();
    const code = editor.getValue();
    try {
      if (lang === "java") await runJava(code, token);
      else await runPython(code, token);
    } catch (e) {
      if (token === runToken) fail(e);
    } finally {
      if (token === runToken) $("run").disabled = false;
    }
  }

  // ================================================================ start
  function fromHash() {
    const m = /^#l(\d+)-([\w]+)-(java|python)$/.exec(location.hash);
    if (!m) return false;
    const li = LESSONS.findIndex((L) => L.n === +m[1]);
    if (li < 0) return false;
    const ei = Math.max(0, LESSONS[li].examples.findIndex((e) => e.id === m[2]));
    lang = m[3];
    select(li, ei, true);
    return true;
  }
  window.addEventListener("hashchange", fromHash);
  const boot = () => { if (!P) return setTimeout(boot, 30); if (!fromHash()) select(0, 0); };
  boot();
})();
