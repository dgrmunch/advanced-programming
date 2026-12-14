"""Visual world for the Advanced Programming playground.
Every call sends a small drawing instruction to the page, which draws it on the canvas."""

def _cmd(*parts):
    print("@@W " + "|".join(str(p).replace("|", "/").replace("\n", " ") for p in parts), flush=True)

def _n(v):
    return round(float(v), 2)

def size(width, height):
    """Size of the world in pixels (default 600 x 400)."""
    _cmd("size", int(width), int(height))

def background(color):
    _cmd("bg", color)

def clear():
    """Erases everything (use it before drawing a new animation frame)."""
    _cmd("clear")

def sleep(ms):
    """Waits some milliseconds before drawing what comes next (animations)."""
    _cmd("sleep", int(ms))

def circle(x, y, radius, color):
    _cmd("circle", _n(x), _n(y), _n(radius), color)

def rect(x, y, width, height, color):
    _cmd("rect", _n(x), _n(y), _n(width), _n(height), color)

def line(x1, y1, x2, y2, color):
    _cmd("line", _n(x1), _n(y1), _n(x2), _n(y2), color)

def polygon(color, *points):
    """polygon("red", x1, y1, x2, y2, x3, y3, ...)"""
    _cmd("polygon", color, *[_n(p) for p in points])

def text(x, y, txt, color, size=16):
    _cmd("text", _n(x), _n(y), int(size), color, txt)


class Check:
    """Tiny visual test helper (Lesson 6). Each check is drawn as a green or red tile."""
    count = 0
    passed = 0

    @staticmethod
    def equal(name, expected, actual):
        if isinstance(expected, (int, float)) and isinstance(actual, (int, float)):
            ok = abs(expected - actual) < 1e-9
        else:
            ok = expected == actual
        Check._record(name, ok, "" if ok else f"expected {expected} but got {actual}")

    @staticmethod
    def is_true(name, condition):
        Check._record(name, bool(condition), "" if condition else "condition was false")

    @staticmethod
    def raises(name, exception_type, func):
        try:
            func()
            Check._record(name, False, "no exception was raised")
        except exception_type:
            Check._record(name, True, "")

    @staticmethod
    def _record(name, ok, detail):
        col, row = Check.count % 3, Check.count // 3
        x, y = 20 + col * 190, 20 + row * 90
        rect(x, y, 175, 75, "#2e9d5b" if ok else "#d64545")
        text(x + 10, y + 28, ("PASS  " if ok else "FAIL  ") + name, "white", 14)
        if not ok:
            text(x + 10, y + 52, detail, "white", 11)
        print(("PASS " if ok else "FAIL ") + name + ("" if ok else " -> " + detail))
        Check.count += 1
        if ok:
            Check.passed += 1

    @staticmethod
    def summary():
        msg = f"{Check.passed} / {Check.count} tests passed"
        text(20, 380, msg, "#2e9d5b" if Check.passed == Check.count else "#d64545", 20)
        print(msg)
