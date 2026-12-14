// Lesson 4 · Exceptions: a bank account that says "no"
// Click the green button to deposit 50, the red one to withdraw 120.
// If there isn't enough money, the account THROWS an exception and we CATCH it.

BankAccount account;
String message = "Try to withdraw more than you have!";
String messageColor = "#333";

void setup() {
    size(600, 400);
    account = new BankAccount(100);
}

void draw() {
    background(255);
    // the balance as a big bar
    noStroke();
    fill("#2a9d8f");
    rect(60, 320 - account.getBalance(), 120, account.getBalance());
    fill(30);
    textSize(28);
    textAlign("center");
    text(round(account.getBalance()) + " EUR", 120, 360);

    button(260, 120, "#2e9d5b", "Deposit 50");
    button(260, 200, "#d64545", "Withdraw 120");

    fill(messageColor);
    textSize(15);
    textAlign("left");
    text(message, 260, 300);
}

void button(double x, double y, String color, String label) {
    fill(color);
    rect(x, y, 200, 50, 10);
    fill(255);
    textSize(18);
    textAlign("center");
    text(label, x + 100, y + 32);
}

void mousePressed() {
    if (mouseX > 260 && mouseX < 460 && mouseY > 120 && mouseY < 170) {
        account.deposit(50);
        message = "Deposit OK";
        messageColor = "#2e9d5b";
    }
    if (mouseX > 260 && mouseX < 460 && mouseY > 200 && mouseY < 250) {
        try {
            account.withdraw(120);
            message = "Withdrawal OK";
            messageColor = "#2e9d5b";
        } catch (InsufficientBalanceException e) {
            message = "Rejected: " + e.getMessage();
            messageColor = "#d64545";
        }
    }
}

class InsufficientBalanceException extends Exception {
    InsufficientBalanceException(String msg) { super(msg); }
}

class BankAccount {
    private double balance;

    BankAccount(double initialBalance) { balance = initialBalance; }

    double getBalance() { return balance; }

    void deposit(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Deposit must be positive");
        balance += amount;
    }

    void withdraw(double amount) throws InsufficientBalanceException {
        if (amount > balance) {
            throw new InsufficientBalanceException("you only have " + round(balance) + " EUR");
        }
        balance -= amount;
    }
}
