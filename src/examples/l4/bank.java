// Lesson 4 · Exceptions: a bank account that refuses bad operations
// Each operation is drawn as a bar. Rejected operations appear in red with their message.

class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

class BankAccount {
    private double balance;

    public BankAccount(double initialBalance) {
        balance = initialBalance;
    }

    public double getBalance() { return balance; }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit must be positive");
        }
        balance += amount;
    }

    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount > balance) {
            throw new InsufficientBalanceException("Can't withdraw " + amount + ", balance is " + balance);
        }
        balance -= amount;
    }
}

public class Main {
    static int step = 0;

    static void drawStep(String label, double balance, String error) {
        double x = 30 + step * 70;
        double h = balance / 2;
        World.rect(x, 330 - h, 50, h, error == null ? "#2a9d8f" : "#cccccc");
        World.text(x, 350, label, "#333", 12);
        World.text(x, 320 - h, (int) balance, "#333", 12);
        if (error != null) {
            World.text(x + 8, 300 - h, "X", "#d64545", 30);
            World.text(30, 40 + step * 4, error, "#d64545", 13);
        }
        step++;
        World.sleep(500);
    }

    public static void main(String[] args) {
        World.background("white");
        World.line(20, 330, 580, 330, "#999");
        BankAccount account = new BankAccount(200);
        double[] operations = { +150, -100, -500, +50, -0.0, -200, +300 };

        for (double op : operations) {
            String label = (op >= 0 ? "+" : "") + (int) op;
            try {
                if (op > 0) account.deposit(op);
                else if (op < 0) account.withdraw(-op);
                else account.deposit(op);                 // a deposit of 0 is not allowed
                drawStep(label, account.getBalance(), null);
            } catch (InsufficientBalanceException e) {
                System.out.println("Rejected: " + e.getMessage());
                drawStep(label, account.getBalance(), e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid: " + e.getMessage());
                drawStep(label, account.getBalance(), e.getMessage());
            } finally {
                System.out.println("Balance after " + label + ": " + account.getBalance());
            }
        }
    }
}
