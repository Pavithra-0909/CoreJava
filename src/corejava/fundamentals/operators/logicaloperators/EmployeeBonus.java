package corejava.fundamentals.operators.logicaloperators;
import java.util.Scanner;
public class EmployeeBonus {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);

	        System.out.print("Enter years of experience: ");
	        int experience = sc.nextInt();

	        System.out.print("Enter rating: ");
	        int rating = sc.nextInt();

	        String result = experience >= 5 && rating >= 4 ? "Bonus" : "No Bonus";

	        System.out.println("Result: " + result);
	        sc.close();
	}

}
