package corejava.fundamentals.operators.logicaloperators;
import java.util.Scanner;
public class AgeRestriction {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        String result = age >= 18 ? "Allowed" : "Not Allowed";

        System.out.println("Result: " + result);
        sc.close();

	}

}
