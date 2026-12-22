package corejava.assignments.scannerandvariables;
import java.util.Scanner;
public class Temperature_Conversion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Temperature in Celsius: ");
		double celsius=sc.nextDouble();
		double fahrenheit=(celsius*9/5)+32;
		System.out.println("Temperature in Fahrenheit= "+fahrenheit);
	}
}
