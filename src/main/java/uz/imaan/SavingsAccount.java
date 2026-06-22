package uz.imaan;



public class SavingsAccount extends BankAccount{
      private double interestRate;

    public SavingsAccount(String owner, double balance, double interestRate) {
        super(owner, balance);
        this.interestRate=interestRate;
    }

    public void addInterest() {
        balance += balance * interestRate / 100;
    }
    public void showInfo() {
        System.out.println("owner: " + getOwner());
        System.out.println("balans: " + getBalance());
        System.out.println("Interest Rate: " + interestRate);
    }
}
