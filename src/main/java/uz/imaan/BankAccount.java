package uz.imaan;

public class BankAccount {
    private String owner;
    protected double balance;

    public BankAccount(String owner, double balance) {
        this.owner = owner;
        if (balance >= 0) {
            this.balance = balance;
        } else {
            this.balance = 0;
        }
    }
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Insufficient funds");
        }
    }
    public String getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

}
