package corejava.oop.inheritance.scenarios.bankinginterestcalculationsystem;
import java.util.Scanner;
public class BankAccountMain {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		String[] accountNames = {
			    "Savings Account",
			    "Current Account",
			    "Fixed Deposit Account"
			};

		BankAccount[] accounts=new BankAccount[3];
		accounts[0]=new SavingAccount();
		accounts[1]=new CurrentAccount();
		accounts[2]=new FixedDepositAccount();
		
		  System.out.print("Enter amount: ");
	      double amount=sc.nextDouble();
			
		for (int i = 0;i<accounts.length;i++) {
			 System.out.println("\n" + accountNames[i]);

            System.out.print("Enter rate: ");
            int rate=sc.nextInt();

            accounts[i].setRate(rate);
        }
	
		for (int i = 0; i < accounts.length; i++) {
		      accounts[i].calculateInterest(amount);
        }
		sc.close();
	}
}
