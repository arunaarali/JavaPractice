package javapractice2026.Interface;

import java.util.ArrayList;
import java.util.List;

/*
4. Write a Java programming to create a banking system with three classes - Bank, Account, SavingsAccount, and CurrentAccount.
The bank should have a list of accounts and methods for adding them.
Accounts should be an interface with methods to deposit, withdraw, calculate interest, and view balances.
SavingsAccount and CurrentAccount should implement the Account interface and have their own unique methods.
*/
public interface Account {
    void deposit(double amount);
    void withdraw(double amount);
    double calculateInterest();
    void viewBalance();

}

//bank class should have list of accounts
class Bank{
    private String bankName;
    private List<Account> accounts;

    public Bank(String bankName){
        this.bankName = bankName;
        this.accounts = new ArrayList<>();
    }

    public void addAccount(Account account){
        System.out.println("New account added to "+bankName);

    }

    public void displayAllBalances() {
        System.out.println("\n--- " + bankName + " Account Summary ---");
        for (Account acc : accounts) {
            acc.viewBalance();
        }
        System.out.println("------------------------------------");
    }

}
class SavingsAccount implements Account{
    private String accountNumber;
    private double balance;
    private double interestRate;

    public SavingsAccount(String accountNumber, double initialBalance, double interestRate) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
        this.interestRate = interestRate;
    }

    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.printf("Savings [%s]: Deposited $%.2f%n", accountNumber, amount);
        }
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.printf("Savings [%s]: Withdrew $%.2f%n", accountNumber, amount);
        } else {
            System.out.printf("Savings [%s]: Insufficient funds for withdrawal.%n", accountNumber);
        }
    }

    @Override
    public double calculateInterest() {
        return balance * interestRate;

    }

    @Override
    public void viewBalance() {
        System.out.printf("Savings [%s] Current Balance: $%.2f%n", accountNumber, balance);
    }

    // Unique method for SavingsAccount
    public void applyInterest() {
        double interest = calculateInterest();
        balance += interest;
        System.out.printf("Savings [%s]: Applied $%.2f in interest.%n", accountNumber, interest);
    }
}
class CurrentAccount implements Account {

    private String accountNumber;
    private double balance;
    private double overdraftLimit;

    public CurrentAccount(String accountNumber, double initialBalance, double overdraftLimit) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
        this.overdraftLimit = overdraftLimit;
    }


    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.printf("Current [%s]: Deposited $%.2f%n", accountNumber, amount);
        }
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 0 && (balance + overdraftLimit) >= amount) {
            balance -= amount;
            System.out.printf("Current [%s]: Withdrew $%.2f%n", accountNumber, amount);
        } else {
            System.out.printf("Current [%s]: Exceeds overdraft limit.%n", accountNumber);
        }
    }

    @Override
    public double calculateInterest() {
        // Current accounts typically do not earn interest
        return 0.0;
    }

    @Override
    public void viewBalance() {
        System.out.printf("Current [%s] Current Balance: $%.2f%n", accountNumber, balance);
    }

    // Unique method for CurrentAccount
    public void checkOverdraftRemaining() {
        double available = balance + overdraftLimit;
        System.out.printf("Current [%s] Available Funds (including overdraft): $%.2f%n", accountNumber, available);
    }
}
