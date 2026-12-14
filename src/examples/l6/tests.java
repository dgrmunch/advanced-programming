// Lesson 6 · Unit testing: make it green!
// Each check is a tile: green = PASS, red = FAIL.
// BankAccount has TWO BUGS on purpose. Find them, fix them, press Run again.

void setup() {
    size(600, 400);
    background("#f7f7f7");

    // Arrange, Act, Assert
    BankAccount a = new BankAccount(100);
    a.deposit(50);
    checkEqual("deposit adds money", 150.0, a.getBalance());

    BankAccount b = new BankAccount(100);
    b.withdraw(30);
    checkEqual("withdraw subtracts", 70.0, b.getBalance());

    BankAccount c = new BankAccount(100);
    checkThrows("can't overdraw", () -> c.withdraw(500));

    BankAccount d = new BankAccount(100);
    checkThrows("no negative deposit", () -> d.deposit(-10));

    BankAccount e = new BankAccount(0);
    checkEqual("starts at zero", 0.0, e.getBalance());

    checkSummary();
}

class BankAccount {
    private double balance;

    BankAccount(double initialBalance) {
        balance = initialBalance;
    }

    double getBalance() { return balance; }

    void deposit(double amount) {
        // BUG 1: a negative deposit should throw an IllegalArgumentException
        balance += amount;
    }

    void withdraw(double amount) {
        if (amount > balance) {
            throw new IllegalStateException("Insufficient balance");
        }
        balance = balance - amount - 1;   // BUG 2: who is stealing 1 euro?
    }
}
