# Lesson 6 · Unit testing: make it green!
# Each check is a tile: green = PASS, red = FAIL.
# BankAccount has TWO BUGS on purpose. Find them, fix them, press Run again.

class BankAccount:
    def __init__(self, initial_balance):
        self._balance = initial_balance

    def get_balance(self):
        return self._balance

    def deposit(self, amount):
        # BUG 1: a negative deposit should raise a ValueError
        self._balance += amount

    def withdraw(self, amount):
        if amount > self._balance:
            raise ValueError("Insufficient balance")
        self._balance = self._balance - amount - 1   # BUG 2: who is stealing 1 euro?

def setup():
    size(600, 400)
    background("#f7f7f7")

    # Arrange, Act, Assert
    a = BankAccount(100)
    a.deposit(50)
    checkEqual("deposit adds money", 150, a.get_balance())

    b = BankAccount(100)
    b.withdraw(30)
    checkEqual("withdraw subtracts", 70, b.get_balance())

    c = BankAccount(100)
    checkRaises("can't overdraw", ValueError, lambda: c.withdraw(500))

    d = BankAccount(100)
    checkRaises("no negative deposit", ValueError, lambda: d.deposit(-10))

    e = BankAccount(0)
    checkEqual("starts at zero", 0, e.get_balance())

    checkSummary()
