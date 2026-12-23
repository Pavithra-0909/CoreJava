package corejava.fundamentals.operators.logicaloperators;
import java.util.Scanner;

public class DrivingLicense {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        System.out.print("Do you have Aadhaar? (true/false): ");
        boolean hasAadhaar = sc.nextBoolean();

        String result = age >= 18 && hasAadhaar ? "Eligible" : "Not Eligible";

        System.out.println("Result: " + result);

        sc.close();
	}

}
