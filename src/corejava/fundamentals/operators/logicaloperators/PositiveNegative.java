package corejava.fundamentals.operators.logicaloperators;
import java.util.Scanner;
public class PositiveNegative {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);

	        System.out.print("Enter a number: ");
	        int num = sc.nextInt();

	        String result = num >= 0 ? "Positive" : "Negative";

	        System.out.println("Result: " + result);

	}

}
