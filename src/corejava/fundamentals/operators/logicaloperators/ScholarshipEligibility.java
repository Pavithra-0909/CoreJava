package corejava.fundamentals.operators.logicaloperators;
import java.util.Scanner;
public class ScholarshipEligibility {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter marks: ");
        int marks = sc.nextInt();

        System.out.print("Are you in sports quota? (true/false): ");
        boolean sportsQuota = sc.nextBoolean();

        String result = marks > 90 || sportsQuota ? "Scholarship Eligible" : "Not Eligible";

        System.out.println("Result: " + result);


	}

}
