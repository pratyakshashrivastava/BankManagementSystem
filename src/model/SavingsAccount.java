package model;

public class SavingsAccount extends Account {
 private double minimumBalance = 1000.00;
    public SavingsAccount(int accountNumber, String holderName, double balance) {
        super(accountNumber, holderName, balance);
    }

    public String getAccountType() {
        return "Savings Account";
    }
    public double calculateInterest(){
        double interest;
        double rate = 4;
        interest = balance * rate/100;
        return  interest;
    }

 @Override
    public void withdrawal(double amount) {
        if (amount <= 0) {
            System.out.println("Cannot Withdraw money , Invalid amount");
        } else if(balance - amount < minimumBalance ){
            System.out.println("Cannot Withdraw. Minimum balance of ₹"+minimumBalance);
        }else{
            balance = balance - amount;
            System.out.println("Withdrawal Successful:"+ amount);
        }
    }

}