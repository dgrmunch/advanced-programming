// Lesson 6 · Unit testing, visually
// Each check is a tile: green = PASS, red = FAIL.
// The BankAccount below has TWO BUGS on purpose. Find them, fix them, and make everything green!

class BankAccount {
    private double balance;

    public BankAccount(double initialBalance) {
        balance = initialBalance;
    }

    public double getBalance() { return balance; }

    public void deposit(double amount) {
        // BUG 1: negative deposits should throw an IllegalArgumentException
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount > balance) {
            throw new IllegalStateException("Insufficient balance");
        }
        balance = balance - amount - 1; // BUG 2: who is stealing 1 euro?
    }
}

public class Main {
    public static void main(String[] args) {
        World.background("#f7f7f7");

        // Arrange, Act, Assert
        BankAccount a = new BankAccount(100);
        a.deposit(50);
        Check.equal("deposit adds money", 150.0, a.getBalance());

        BankAccount b = new BankAccount(100);
        b.withdraw(30);
        Check.equal("withdraw subtracts", 70.0, b.getBalance());

        BankAccount c = new BankAccount(100);
        Check.throwsException("can't overdraw", () -> c.withdraw(500));

        BankAccount d = new BankAccount(100);
        Check.throwsException("no negative deposit", () -> d.deposit(-10));

        BankAccount e = new BankAccount(0);
        Check.equal("starts at zero", 0.0, e.getBalance());

        Check.summary();
    }
}
