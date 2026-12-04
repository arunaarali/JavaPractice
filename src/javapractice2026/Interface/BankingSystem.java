package javapractice2026.Interface;

public class BankingSystem {

    public static void main(String[] args) {
        Bank myBank = new Bank("City Central Bank");

        // Create accounts
        SavingsAccount savings = new SavingsAccount("SAV-101", 1000.00, 0.05);
        CurrentAccount current = new CurrentAccount("CUR-202", 500.00, 300.00);

        // Add accounts to the bank
        myBank.addAccount(savings);
        myBank.addAccount(current);
        System.out.println();

        // Perform SavingsAccount operations
        savings.deposit(200.00);
        savings.applyInterest(); // Unique method
        savings.withdraw(150.00);

        System.out.println();

        // Perform CurrentAccount operations
        current.withdraw(700.00); // Uses $200 of the $300 overdraft
        current.checkOverdraftRemaining(); // Unique method

        // View all accounts managed by the bank
        myBank.displayAllBalances();

    }

}



