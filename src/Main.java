import model. SavingsAccount  ;
import model. CurrentAccount  ;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        SavingsAccount  acc1 = new  SavingsAccount (101,"Pratyaksha",120000.00);
     acc1.deposit(20000);
     acc1.withdrawal(50000);
        acc1.calculateInterest();
        acc1.showBalance();

        CurrentAccount acc2 = new CurrentAccount(105 , "kaira", 50000.0);
        acc2.deposit(60000);
        acc2.withdrawal(10000);
        acc2.showBalance();
        acc2.calculateInterest();


    }
}