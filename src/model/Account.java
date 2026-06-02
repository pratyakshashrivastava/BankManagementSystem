package model;

public abstract class Account {
    // protected because only child classes should access them
    protected int accountNumber;
    protected String holderName;
    protected double balance;

    public abstract String getAccountType();
    public abstract double calculateInterest();


    public Account(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }
    public int getAccountNumber(){
        return accountNumber;
    }
    public String getHolderName(){
        return holderName;
    }
    public double getBalance(){
        return balance;
    }


    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Error: Enter deposit-able amount");
        } else {
            balance = balance + amount;
            System.out.println("Deposited successfully: " + amount);
        }
    }
public void withdrawal(double amount){
        if(balance< amount){
            System.out.println("Insufficient balance");
        }
        else{
            balance = balance - amount;
            System.out.println("Withdrawal Successful: "+ amount);
        }
}
public void  showBalance(){
    System.out.println("current balance: " + balance);
}
}