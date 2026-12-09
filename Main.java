public class Main {
    public static void main(String[] args) {
        // Each call to new creates a separate object with its own balance.
        BankAccount checking = new BankAccount(100);
        BankAccount savings = new BankAccount(200);

        // This deposit changes only the checking object.
        checking.deposit(50);

        System.out.println("Checking: $" + checking.getBalance());
        System.out.println("Savings: $" + savings.getBalance());
    }
}

// The class defines the data and behavior shared by bank accounts.
class BankAccount {
    private int balance;

    public BankAccount(int startingBalance) {
        balance = startingBalance;
    }

    public void deposit(int amount) {
        balance += amount;
    }

    public int getBalance() {
        return balance;
    }
}
