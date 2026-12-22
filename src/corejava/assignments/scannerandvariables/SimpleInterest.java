package corejava.assignments.scannerandvariables;
import java.util.Scanner;
public class SimpleInterest {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Principal Amount: ");
		long Principal_amount=sc.nextLong();
		System.out.print("Enter Rate of Interest: ");
		double Rate=sc.nextDouble();
		System.out.print("Enter Time: ");
		int Time=sc.nextInt();
		long Simple_Interest=(Principal_amount*(long)Rate*Time)/100;
		System.out.println("Simple Interest= "+Simple_Interest);
	}
}
