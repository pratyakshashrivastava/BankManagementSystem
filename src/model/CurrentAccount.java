package model;

import java.sql.SQLOutput;

public class CurrentAccount extends Account {
    private double overdraftLimit = 10000.00;

    public CurrentAccount(int AccountNumber, String HolderName, double Balance) {
        super(AccountNumber, HolderName, Balance);
    }

    public String getAccountType() {
        return "Current Account";

    }
    @Override
    public double  calculateInterest(){
        System.out.println("No interest for Current Account");
        return 0.0;
    }
    @Override
    public void withdrawal(double amount){
        if(amount<=0){
            System.out.println("Can't withdraw! Enter valid amount");
        }
        else if(balance- amount < -overdraftLimit){
            System.out.println("Overdraft Limit exceeded");
        }
        else{
            balance = balance - amount;
            System.out.println("Money Withdrawal successfully!");
        }
    }

}

