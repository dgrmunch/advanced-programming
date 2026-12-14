# Lesson 6 · Unit testing, visually
# Each check is a tile: green = PASS, red = FAIL.
# The BankAccount below has TWO BUGS on purpose. Find them, fix them, and make everything green!
from world import *

class BankAccount:
    def __init__(self, initial_balance):
        self._balance = initial_balance

    def get_balance(self):
        return self._balance

    def deposit(self, amount):
        # BUG 1: negative deposits should raise a ValueError
        self._balance += amount

    def withdraw(self, amount):
        if amount > self._balance:
            raise ValueError("Insufficient balance")
        self._balance = self._balance - amount - 1  # BUG 2: who is stealing 1 euro?

background("#f7f7f7")

# Arrange, Act, Assert
a = BankAccount(100)
a.deposit(50)
Check.equal("deposit adds money", 150, a.get_balance())

b = BankAccount(100)
b.withdraw(30)
Check.equal("withdraw subtracts", 70, b.get_balance())

c = BankAccount(100)
Check.raises("can't overdraw", ValueError, lambda: c.withdraw(500))

d = BankAccount(100)
Check.raises("no negative deposit", ValueError, lambda: d.deposit(-10))

e = BankAccount(0)
Check.equal("starts at zero", 0, e.get_balance())

Check.summary()
