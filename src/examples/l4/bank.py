# Lesson 4 · Exceptions: a bank account that refuses bad operations
# Each operation is drawn as a bar. Rejected operations appear in red with their message.
from world import *

class InsufficientBalanceError(Exception):
    pass

class BankAccount:
    def __init__(self, initial_balance):
        self._balance = initial_balance

    def get_balance(self):
        return self._balance

    def deposit(self, amount):
        if amount <= 0:
            raise ValueError("Deposit must be positive")
        self._balance += amount

    def withdraw(self, amount):
        if amount > self._balance:
            raise InsufficientBalanceError(f"Can't withdraw {amount}, balance is {self._balance}")
        self._balance -= amount

step = 0

def draw_step(label, balance, error=None):
    global step
    x = 30 + step * 70
    h = balance / 2
    rect(x, 330 - h, 50, h, "#2a9d8f" if error is None else "#cccccc")
    text(x, 350, label, "#333", 12)
    text(x, 320 - h, int(balance), "#333", 12)
    if error:
        text(x + 8, 300 - h, "X", "#d64545", 30)
        text(30, 40 + step * 4, error, "#d64545", 13)
    step += 1
    sleep(500)

background("white")
line(20, 330, 580, 330, "#999")
account = BankAccount(200)

for op in [+150, -100, -500, +50, 0, -200, +300]:
    label = f"{op:+d}"
    try:
        if op < 0:
            account.withdraw(-op)
        else:
            account.deposit(op)        # a deposit of 0 is not allowed
        draw_step(label, account.get_balance())
    except InsufficientBalanceError as e:
        print("Rejected:", e)
        draw_step(label, account.get_balance(), str(e))
    except ValueError as e:
        print("Invalid:", e)
        draw_step(label, account.get_balance(), str(e))
    finally:
        print(f"Balance after {label}: {account.get_balance()}")
