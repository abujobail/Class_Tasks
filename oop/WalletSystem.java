class Wallet {

    
    private static int idCounter = 1000;// Static variable to generate unique IDs


    private final int id;// Unique ID for each wallet
    private double balance;
    private String lastWithdrawMode;

    
    Wallet() {
        this.id = idCounter++;
        this.balance = 0;
        this.lastWithdrawMode = "NONE";
    }

    
    Wallet(double balance) {//
        this.id = idCounter++;
        this.balance = balance;
        this.lastWithdrawMode = "NONE";
    }

    void deposit(double amount) {// Task 3: Deposit method
        this.balance += amount;
    }

    // Task 4: Withdraw (normal)
    void withdraw(double amount) {
        if (amount <= this.balance) {
            this.balance -= amount;
            this.lastWithdrawMode = "NORMAL";
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    // Task 4: Withdraw (overloaded with mode)
    void withdraw(double amount, String mode) {
        if (amount <= this.balance) {
            this.balance -= amount;
            this.lastWithdrawMode = mode;
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    // Show wallet details
    void show() {
        System.out.println("Wallet ID: " + id);
        System.out.println("Balance: " + balance);
        System.out.println("Last Withdraw Mode: " + lastWithdrawMode);
        System.out.println("-----------------------");
    }

    // Task 5: Utility method (add bonus)
    static void addBonus(Wallet w, double amount) {
        w.balance += amount;
    }
}

public class WalletSystem {

    // Task 1: Procedural style functions
    static double deposit(double balance, double amount) {
        return balance + amount;
    }

    static double withdraw(double balance, double amount) {
        if (amount <= balance) {
            return balance - amount;
        } else {
            System.out.println("Insufficient balance!");
            return balance;
        }
    }

    public static void main(String[] args) {

        // ---------------- TASK 1 ----------------
        double balance1 = 500;
        double balance2 = 1000;

        balance1 = deposit(balance1, 200);
        balance2 = withdraw(balance2, 300);

        System.out.println("Balance1: " + balance1);
        System.out.println("Balance2: " + balance2);

        // ---------------- TASK 2,3,4 ----------------
        Wallet w1 = new Wallet();
        Wallet w2 = new Wallet(1000);

        w1.deposit(200);
        w1.withdraw(100);

        w2.deposit(500);
        w2.withdraw(200, "ATM");

        // ---------------- TASK 5 ----------------
        Wallet.addBonus(w1, 50);
        Wallet.addBonus(w2, 100);

        w1.show();
        w2.show();

        // Reference swap test (Task 5 concept)
        swapTest(w1, w2);
    }

    // Task 5: Reference swap demonstration
    static void swapTest(Wallet a, Wallet b) {
        Wallet temp = a;
        a = b;
        b = temp;

        System.out.println("Inside swapTest (no real effect outside)");
        a.show();
        b.show();
    }
}