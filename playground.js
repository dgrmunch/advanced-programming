/* Advanced Programming · Live playground
 * Java: compiled and run in the browser with CheerpJ (javac from tools.jar).
 * Python: run in the browser with Pyodide.
 * Both talk to the canvas through a tiny text protocol: lines that start with "@@W ".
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

  // ---------------------------------------------------------------- state
  let lessonIdx = 0, exampleIdx = 0;
  let lang = store.get("ap:lang") || "java";
  let running = false;

  // ---------------------------------------------------------------- editor
  const editor = CodeMirror($("editor"), {
    lineNumbers: true, indentUnit: 4, tabSize: 4, indentWithTabs: false,
    matchBrackets: true, autoCloseBrackets: true,
    extraKeys: {
      "Ctrl-Enter": () => run(), "Cmd-Enter": () => run(),
      Tab: (cm) => cm.somethingSelected() ? cm.indentSelection("add") : cm.replaceSelection("    ", "end"),
    },
  });
  editor.on("change", () => { if (!loadingCode) store.set(key(), editor.getValue()); });
  let loadingCode = false;

  const lesson = () => LESSONS[lessonIdx];
  const example = () => lesson().examples[exampleIdx];
  const key = () => `ap:l${lesson().n}:${example().id}:${lang}`;

  // ---------------------------------------------------------------- UI rendering
  function renderLessons() {
    const nav = $("lessons");
    nav.innerHTML = "";
    LESSONS.forEach((L, i) => {
      const b = document.createElement("button");
      b.innerHTML = `<b>${L.n}</b>${L.title}`;
      b.className = i === lessonIdx ? "active" : "";
      b.onclick = () => select(i, 0);
      nav.appendChild(b);
    });
  }

  function renderLesson() {
    const L = lesson();
    $("lesson-title").innerHTML = `<span>Lesson ${L.n}.</span> ${L.title}`;
    $("lesson-summary").textContent = L.summary;
    $("lesson-pdf").href = L.pdf;
    const box = $("examples");
    box.innerHTML = "";
    L.examples.forEach((ex, i) => {
      const b = document.createElement("button");
      b.className = "ex" + (i === exampleIdx ? " active" : "");
      b.innerHTML = `<strong></strong><span></span>`;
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
      b.title = b.disabled ? "This example is only available in " + (lang === "java" ? "Java" : "Python") : "";
    });
    loadingCode = true;
    editor.setOption("mode", lang === "java" ? "text/x-java" : "python");
    editor.setValue(store.get(key()) || ex[lang]);
    editor.clearHistory();
    loadingCode = false;
  }

  function select(li, ei, fromHash) {
    lessonIdx = li; exampleIdx = ei;
    renderLessons(); renderLesson(); renderLang();
    if (!fromHash) history.replaceState(null, "", `#l${lesson().n}-${example().id}-${lang}`);
    world.reset(); term.clear();
    term.sys(`Lesson ${lesson().n} · ${example().title}. Press ▶ Run.`);
  }

  document.querySelectorAll("#lang button").forEach((b) => {
    b.onclick = () => {
      if (b.disabled) return;
      lang = b.dataset.lang; store.set("ap:lang", lang);
      renderLang();
      history.replaceState(null, "", `#l${lesson().n}-${example().id}-${lang}`);
    };
  });
  $("reset").onclick = () => {
    if (!confirmReset()) return;
    store.del(key()); renderLang();
  };
  function confirmReset() {
    return editor.getValue() === example()[lang] || window.confirm("Discard your changes and restore the original example?");
  }
  $("run").onclick = () => run();
  $("clear-console").onclick = () => term.clear();

  // ---------------------------------------------------------------- console
  const term = {
    el: $("term"),
    clear() { this.el.innerHTML = ""; },
    write(text, cls) {
      const span = document.createElement("span");
      if (cls) span.className = cls;
      span.textContent = text + "\n";
      this.el.appendChild(span);
      this.el.scrollTop = this.el.scrollHeight;
    },
    out(t) { this.write(t); }, err(t) { this.write(t, "err"); }, sys(t) { this.write(t, "sys"); },
  };

  function setStatus(text, state) {
    $("status").textContent = text;
    $("dot").className = "dot" + (state ? " " + state : "");
  }

  // ---------------------------------------------------------------- world (canvas + player)
  const world = (function () {
    const canvas = $("world");
    const ctx = canvas.getContext("2d");
    let W = 600, H = 400, bg = "#ffffff";
    let scene = [], queue = [], pumping = false, generation = 0;

    function resize() {
      const dpr = window.devicePixelRatio || 1;
      canvas.width = W * dpr; canvas.height = H * dpr;
      ctx.setTransform(dpr, 0, 0, dpr, 0, 0);
    }
    function render() {
      ctx.fillStyle = bg; ctx.fillRect(0, 0, W, H);
      for (const c of scene) draw(c);
    }
    function draw(c) {
      const a = c.args;
      switch (c.op) {
        case "circle":
          ctx.beginPath(); ctx.arc(+a[0], +a[1], Math.max(0, +a[2]), 0, Math.PI * 2);
          ctx.fillStyle = a[3]; ctx.fill(); break;
        case "rect":
          ctx.fillStyle = a[4]; ctx.fillRect(+a[0], +a[1], +a[2], +a[3]); break;
        case "line":
          ctx.beginPath(); ctx.moveTo(+a[0], +a[1]); ctx.lineTo(+a[2], +a[3]);
          ctx.strokeStyle = a[4]; ctx.lineWidth = 2; ctx.lineCap = "round"; ctx.stroke(); break;
        case "polygon": {
          ctx.beginPath();
          for (let i = 1; i + 1 < a.length; i += 2) (i === 1 ? ctx.moveTo : ctx.lineTo).call(ctx, +a[i], +a[i + 1]);
          ctx.closePath(); ctx.fillStyle = a[0]; ctx.fill(); break;
        }
        case "text": {
          const txt = a.slice(4).join("|");
          const mono = / {2,}/.test(txt);
          ctx.font = `${+a[2] || 16}px ${mono ? '"JetBrains Mono", monospace' : "Inter, system-ui, sans-serif"}`;
          ctx.fillStyle = a[3]; ctx.textBaseline = "alphabetic";
          ctx.fillText(txt, +a[0], +a[1]); break;
        }
      }
    }
    const wait = (ms) => new Promise((r) => setTimeout(r, ms));

    async function pump() {
      if (pumping) return;
      pumping = true;
      const gen = generation;
      while (queue.length && gen === generation) {
        const c = queue.shift();
        if (c.op === "sleep") { render(); await wait(Math.min(5000, Math.max(0, +c.args[0]))); continue; }
        if (c.op === "clear") scene = [];
        else if (c.op === "bg") bg = c.args[0];
        else if (c.op === "size") { W = Math.max(50, Math.min(2000, +c.args[0])); H = Math.max(50, Math.min(2000, +c.args[1])); resize(); }
        else scene.push(c);
      }
      if (gen === generation) render();
      pumping = false;
      if (queue.length) pump();
    }

    function decode(s) {
      return s.replace(/\\u([0-9a-fA-F]{4})/g, (_, h) => String.fromCharCode(parseInt(h, 16)));
    }

    return {
      reset() {
        generation++; queue = []; scene = []; bg = "#ffffff"; W = 600; H = 400; pumping = false;
        resize(); render();
      },
      command(line) {
        const parts = decode(line).split("|");
        queue.push({ op: parts[0], args: parts.slice(1) });
        pump();
      },
      idle() { return new Promise(async (r) => { while (queue.length || pumping) await wait(50); r(); }); },
    };
  })();

  // Lines coming from the program: drawing commands go to the world, the rest to the console
  function handleLine(line, isErr) {
    if (line.startsWith("@@W ")) world.command(line.slice(4));
    else if (isErr) term.err(line);
    else term.out(line);
  }

  // ---------------------------------------------------------------- Python (Pyodide)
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
        py.FS.writeFile("/home/pyodide/world.py", RUNTIME.python);
        return py;
      })();
      pyodidePromise.catch(() => { pyodidePromise = null; });
    }
    return pyodidePromise;
  }

  async function runPython(code) {
    setStatus("Loading Python…", "busy");
    const py = await getPyodide();
    setStatus("Running…", "busy");
    py.setStdout({ batched: (l) => handleLine(l, false) });
    py.setStderr({ batched: (l) => handleLine(l, false) }); // unittest writes its report to stderr
    py.runPython("import sys\nfor _m in ('world',):\n    sys.modules.pop(_m, None)");
    const globals = py.globals.get("dict")();
    globals.set("__name__", "__main__");
    try {
      await py.runPythonAsync(code, { globals, filename: "main.py" });
      return true;
    } catch (e) {
      const msg = String(e.message || e).split("\n");
      // Hide Pyodide's internal frames, keep the student's part of the traceback
      const start = msg.findIndex((l) => l.includes('File "main.py"'));
      term.err((start > 0 ? ["Traceback (most recent call last):"].concat(msg.slice(start)) : msg).join("\n").trim());
      return false;
    } finally {
      globals.destroy();
    }
  }

  // ---------------------------------------------------------------- Java (CheerpJ)
  let cheerpjPromise = null, javaRun = 0;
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

  // CheerpJ prints System.out / System.err into <pre id="console">. We read it line by line.
  const cjConsole = $("console");
  let cjOffset = 0, cjPartial = "", cjSink = null;
  new MutationObserver(() => {
    const all = cjConsole.textContent;
    if (all.length < cjOffset) cjOffset = 0;
    const chunk = all.slice(cjOffset);
    cjOffset = all.length;
    if (!cjSink) return;
    const lines = (cjPartial + chunk).split("\n");
    cjPartial = lines.pop();
    lines.forEach((l) => cjSink(l.replace(/\r$/, "")));
  }).observe(cjConsole, { childList: true, subtree: true, characterData: true });
  function flushCj() { if (cjPartial && cjSink) cjSink(cjPartial); cjPartial = ""; }

  function toolsJarPath() {
    const url = new URL("tools.jar", window.location.href);
    return "/app" + decodeURIComponent(url.pathname);
  }

  async function runJava(code) {
    if (!/public\s+class\s+Main\b/.test(code)) {
      term.err("Your program needs a  public class Main  with a  public static void main(String[] args)  method.");
      return false;
    }
    setStatus("Loading Java (first time takes a while)…", "busy");
    await getCheerpJ();
    const n = ++javaRun;
    const out = `/files/run${n}/`;
    const enc = new TextEncoder();
    cheerpjAddStringFile(`/str/run${n}/Main.java`, enc.encode(code));
    cheerpjAddStringFile(`/str/run${n}/World.java`, enc.encode(RUNTIME.java));

    let compileOutput = [];
    cjSink = (l) => compileOutput.push(l);
    setStatus("Compiling…", "busy");
    const cp = toolsJarPath() + ":" + out;
    const compiled = await cheerpjRunMain("com.sun.tools.javac.Main", cp,
      `/str/run${n}/Main.java`, `/str/run${n}/World.java`, "-d", out, "-encoding", "UTF-8");
    await new Promise((r) => setTimeout(r, 50));
    flushCj();
    if (compiled !== 0) {
      cjSink = null;
      term.err("Compilation failed:");
      compileOutput.forEach((l) => term.err(l.replace(`/str/run${n}/`, "")));
      return false;
    }
    compileOutput.filter((l) => l.trim()).forEach((l) => term.sys(l.replace(`/str/run${n}/`, "")));

    setStatus("Running…", "busy");
    let sawException = false;
    cjSink = (l) => {
      if (/^Exception in thread|^\s+at |^Caused by:/.test(l)) { sawException = true; term.err(l); }
      else handleLine(l, false);
    };
    const exit = await cheerpjRunMain("Main", out);
    await new Promise((r) => setTimeout(r, 100));
    flushCj();
    cjSink = null;
    return exit === 0 && !sawException;
  }

  // ---------------------------------------------------------------- run
  async function run() {
    if (running) return;
    running = true;
    $("run").disabled = true;
    world.reset(); term.clear();
    const code = editor.getValue();
    const t0 = performance.now();
    let ok = false;
    try {
      ok = lang === "java" ? await runJava(code) : await runPython(code);
    } catch (e) {
      term.err(String(e && e.message ? e.message : e));
    }
    setStatus(ok ? "Playing…" : "Finished with errors", ok ? "busy" : "bad");
    await world.idle();
    const secs = ((performance.now() - t0) / 1000).toFixed(1);
    setStatus(ok ? `Done in ${secs}s` : "Finished with errors", ok ? "ok" : "bad");
    running = false;
    $("run").disabled = false;
  }

  // ---------------------------------------------------------------- start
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
  if (!fromHash()) select(0, 0);
})();
