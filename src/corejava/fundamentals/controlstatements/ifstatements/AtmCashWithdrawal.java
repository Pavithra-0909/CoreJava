package corejava.fundamentals.controlstatements.ifstatements;
import java.util.Scanner;
public class AtmCashWithdrawal {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter your Balance:");
		double balance=sc.nextDouble();
		System.out.print("Set your Pin:");
		int set_pin=sc.nextInt();
		System.out.println("****CASH WITHDRAWAL****");
		System.out.print("Enter your PIN:");
		int pin=sc.nextInt();
		    
		if(pin==set_pin) {
			System.out.print("Enter withdrawal amount:");
			double withdraw=sc.nextDouble();
			if(withdraw<=balance) {
				balance=balance-withdraw;
				System.out.println("Collect Your Cash!");
				System.out.print("Current Balance:₹"+balance);
			}else
				System.out.println("Insufficient Balance!");
		}else {
			System.out.println("Incorrect PIN!");
		}
		sc.close();

	}

}
