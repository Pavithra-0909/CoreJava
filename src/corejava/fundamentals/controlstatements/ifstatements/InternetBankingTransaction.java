package corejava.fundamentals.controlstatements.ifstatements;
import java.util.Scanner;
public class InternetBankingTransaction {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Account Balance: ");
		double account_balance=sc.nextDouble();
		System.out.print("Enter Transfer Ammount: ");
		double transfer_amount=sc.nextDouble(); 
		System.out.print("Enter Account Status: ");
		boolean status=sc.nextBoolean();
		
		if(status) {
			if(account_balance>transfer_amount) {
				System.out.println("Transaction Successful");
			}else {
				System.out.println("Insufficient Balance");
			}
			
		}else {
			System.out.println("Account is InActive");
		}
		sc.close();
	}
}
