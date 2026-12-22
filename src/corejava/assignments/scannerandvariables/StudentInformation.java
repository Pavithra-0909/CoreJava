package corejava.assignments.scannerandvariables;
import java.util.Scanner;
public class StudentInformation {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Student Name: ");
		String Student_name=sc.nextLine();
		System.out.print("Enter Student Age: ");
		int Student_age = sc.nextInt();
		System.out.print("Enter Student Percentage: ");
		float Student_percentage=sc.nextFloat();
		
		System.out.println("*****Student Details*****");
		System.out.println("Student Name: "+Student_name);
		System.out.println("Student Age: "+Student_age);
		System.out.println("Student Percentage: "+Student_percentage);
		sc.close();
	}
}
