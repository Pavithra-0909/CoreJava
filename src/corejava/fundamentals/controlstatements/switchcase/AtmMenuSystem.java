package corejava.fundamentals.controlstatements.switchcase;
import java.util.Scanner;
public class AtmMenuSystem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Balance: ");
		double balance=sc.nextDouble();
		System.out.println("*****ATM MENU*****");
		System.out.println("1. Check Balance\n2. Deposit Money\n3. Withdraw Money\n4. MiniStatement\n5. Exit ");	
		int choice=sc.nextInt();
		switch(choice) {
		case 1: 
			System.out.println("Your balance is Rs."+balance);
			break;
		case 2:
			System.out.print("Enter amount to deposit: ");
			double deposit=sc.nextDouble();
			System.out.println("Deposit Successful: "+(balance+deposit));
			break;
		case 3:
			System.out.print("Enter amount to withdraw: ");
			double withdraw=sc.nextDouble();
			System.out.println("Deposit Successful: "+(balance-withdraw));
			break;
		case 4:
			System.out.println("MiniStatement");
			break;
		case 5:
			System.out.print("Thank You for Visiting!");
			break;
		default:
			System.out.print("Invalid Choice!");		
		}
		 sc.close();
	}   
}
