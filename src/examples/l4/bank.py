# Lesson 4 · Exceptions: a bank account that says "no"
# Click the green button to deposit 50, the red one to withdraw 120.
# If there isn't enough money, the account RAISES an exception and we CATCH it.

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
            raise InsufficientBalanceError(f"you only have {round(self._balance)} EUR")
        self._balance -= amount

account = BankAccount(100)
message, message_color = "Try to withdraw more than you have!", "#333"

def setup():
    size(600, 400)

def button(x, y, color, label):
    fill(color)
    rect(x, y, 200, 50, 10)
    fill(255)
    textSize(18)
    textAlign("center")
    text(label, x + 100, y + 32)

def draw():
    background(255)
    noStroke()
    fill("#2a9d8f")
    rect(60, 320 - account.get_balance(), 120, account.get_balance())
    fill(30)
    textSize(28)
    textAlign("center")
    text(f"{round(account.get_balance())} EUR", 120, 360)
    button(260, 120, "#2e9d5b", "Deposit 50")
    button(260, 200, "#d64545", "Withdraw 120")
    fill(message_color)
    textSize(15)
    textAlign("left")
    text(message, 260, 300)

def mousePressed():
    global message, message_color
    if 260 < mouseX < 460 and 120 < mouseY < 170:
        account.deposit(50)
        message, message_color = "Deposit OK", "#2e9d5b"
    if 260 < mouseX < 460 and 200 < mouseY < 250:
        try:
            account.withdraw(120)
            message, message_color = "Withdrawal OK", "#2e9d5b"
        except InsufficientBalanceError as e:
            message, message_color = f"Rejected: {e}", "#d64545"
