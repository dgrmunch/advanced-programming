"""p5-style API for Python sketches in the playground (students never need to see this file).
Every function draws directly on the p5.js canvas of the page."""
import math as _math
import random as _random
import js as _js

def _p():
    return _js._apP5

PI, TWO_PI, HALF_PI = _math.pi, _math.pi * 2, _math.pi / 2

def _color(args):
    return [a for a in args]

# canvas and color
def size(w, h):
    import sys
    _js._apResize(w, h)
    caller = sys._getframe(1).f_globals   # the student's globals: update width and height
    caller["width"], caller["height"] = _p().width, _p().height

def background(*c): _p().background(*_color(c))
def fill(*c): _p().fill(*_color(c))
def noFill(): _p().noFill()
def stroke(*c): _p().stroke(*_color(c))
def noStroke(): _p().noStroke()
def strokeWeight(w): _p().strokeWeight(w)

# shapes
def circle(x, y, d): _p().circle(x, y, d)
def ellipse(x, y, w, h): _p().ellipse(x, y, w, h)
def rect(x, y, w, h, r=0): _p().rect(x, y, w, h, r)
def square(x, y, s): _p().square(x, y, s)
def line(x1, y1, x2, y2): _p().line(x1, y1, x2, y2)
def point(x, y): _p().point(x, y)
def triangle(x1, y1, x2, y2, x3, y3): _p().triangle(x1, y1, x2, y2, x3, y3)
def quad(x1, y1, x2, y2, x3, y3, x4, y4): _p().quad(x1, y1, x2, y2, x3, y3, x4, y4)
def arc(x, y, w, h, start, stop): _p().arc(x, y, w, h, start, stop)

# text
def text(txt, x, y): _p().text(str(txt), x, y)
def textSize(s): _p().textSize(s)
def textAlign(a): _js._apTextAlign(a)

# transformations
def push(): _p().push()
def pop(): _p().pop()
def translate(x, y): _p().translate(x, y)
def rotate(a): _p().rotate(a)
def scale(s): _p().scale(s)

# animation control
def frameRate(fps): _p().frameRate(fps)
def noLoop(): _js._apNoLoop()
def loop(): _js._apLoop()

# math helpers
def random(a, b=None):
    return _random.random() * a if b is None else a + _random.random() * (b - a)
def dist(x1, y1, x2, y2): return _math.hypot(x2 - x1, y2 - y1)
def map(v, a1, b1, a2, b2): return a2 + (v - a1) * (b2 - a2) / (b1 - a1)
def constrain(v, lo, hi): return max(lo, min(hi, v))
sin, cos, sqrt = _math.sin, _math.cos, _math.sqrt
def floor(v): return int(_math.floor(v))
println = print

# visual tests (Lesson 6)
_checks = {"count": 0, "passed": 0}

def _record(name, ok, detail):
    i = _checks["count"]
    x, y = 20 + (i % 3) * 190, 20 + (i // 3) * 90
    push(); noStroke(); textAlign("left")
    fill("#2e9d5b" if ok else "#d64545"); rect(x, y, 175, 75, 8)
    fill(255); textSize(14); text(("PASS  " if ok else "FAIL  ") + name, x + 10, y + 28)
    if not ok:
        textSize(11); text(detail, x + 10, y + 52)
    pop()
    print(("PASS " if ok else "FAIL ") + name + ("" if ok else " -> " + detail))
    _checks["count"] += 1
    if ok:
        _checks["passed"] += 1

def checkEqual(name, expected, actual):
    if isinstance(expected, (int, float)) and isinstance(actual, (int, float)):
        ok = abs(expected - actual) < 1e-9
    else:
        ok = expected == actual
    _record(name, ok, "" if ok else f"expected {expected} but got {actual}")

def checkTrue(name, condition):
    _record(name, bool(condition), "" if condition else "it was false")

def checkRaises(name, exception_type, func):
    try:
        func()
        _record(name, False, "no exception was raised")
    except exception_type:
        _record(name, True, "")

def checkSummary():
    push(); noStroke(); textSize(20); textAlign("left")
    ok = _checks["passed"] == _checks["count"]
    fill("#2e9d5b" if ok else "#d64545")
    text(f"{_checks['passed']} / {_checks['count']} tests passed", 20, _p().height - 25)
    pop()
    print(f"{_checks['passed']} / {_checks['count']} tests passed")
