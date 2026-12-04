package javapractice2026.Encapsulation;
/*
2. Write a Java program to create a class called BankAccount with private instance variables accountNumber and balance.
Provide public getter and setter methods to access and modify these variables.

 */

class BankAccount{
    private String accountNumber;
    private double balance;

    //constructor to initialize the values
   public void BankAccount(String accountNumber, double balance){
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String getAccountNumber(){
       return accountNumber;
    }

    public double getBalance(){
       return balance;
    }

    public void setAccountNumber(String accountNumber){
       this.accountNumber = accountNumber;
    }

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        }else{
            System.out.println("Insufficient balance!!");
        }
    }

}
public class BankAccountMain {

    public static void main(String[] args){
        BankAccount bankAccount = new BankAccount();


        // Set values using setter methods
        bankAccount.setAccountNumber("1234567890");
        bankAccount.setBalance(10575);

        System.out.println("Account number is: "+bankAccount.getAccountNumber());
        System.out.println("Balance is: $"+bankAccount.getBalance());


    }
}
