abstract class BankAccount {
    private String holderName;
    private double balance;
    public BankAccount(String holderName, double balance) {
        this.holderName = holderName;
        this.balance = balance;
    }
    public String getHolderName() {
        return holderName;
    }
    public double getBalance() {
        return balance;
    }
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount + ". New balance: " + balance);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrew: " + amount + ". Remaining balance: " + balance);
        } else {
            System.out.println("Insufficient funds or invalid amount.");
        }
    }
    protected void updateBalance(double newBalance) {
        this.balance = newBalance;
    }
    public abstract void calculateInterest();
    @Override
    public String toString() {
        return "Account Holder: " + holderName + ", Balance: " + balance;
    }
}
class SavingsAccount extends BankAccount {
    private double interestRate;
    public SavingsAccount(String holderName, double balance, double interestRate) {
        super(holderName, balance);
        this.interestRate = interestRate;
    }
    @Override
    public void calculateInterest() {
        double interest = getBalance() * interestRate;
        System.out.println("Interest earned: " + interest);
        updateBalance(getBalance() + interest);
    }
}
class CurrentAccount extends BankAccount {
    private double overdraftLimit;
    public CurrentAccount(String holderName, double balance, double overdraftLimit) {
        super(holderName, balance);
        this.overdraftLimit = overdraftLimit;
    }
    @Override
    public void withdraw(double amount) {
        if (amount <= getBalance() + overdraftLimit) {
            updateBalance(getBalance() - amount);
            System.out.println("Withdrew: " + amount + ". Remaining balance: " + getBalance());
        } else {
            System.out.println("Withdrawal exceeds overdraft limit.");
        }
    }
    @Override
    public void calculateInterest() {
        System.out.println("Current accounts do not earn interest.");
    }
}
public class Main {
    public static void main(String[] args) {
        BankAccount savings = new SavingsAccount("pawan", 1000, 1);
        BankAccount current = new CurrentAccount("vasistha", 5000, 500);
        System.out.println("\n--- Savings Account ---");
        savings.deposit(200);
        savings.withdraw(150);
        savings.calculateInterest();
        System.out.println(savings);
        System.out.println("\n--- Current Account ---");
        current.deposit(300);
        current.withdraw(700);
        current.calculateInterest();
        System.out.println(current);
    }
}
