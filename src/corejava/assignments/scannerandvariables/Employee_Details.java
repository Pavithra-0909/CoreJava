package corejava.assignments.scannerandvariables;
import java.util.Scanner;
public class Employee_Details {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Employee Name: ");
		String Employee_name=sc.nextLine();
		System.out.print("Enter Employee ID: ");
		String Employee_ID = sc.nextLine();
		System.out.print("Enter Employee Salary: ");
		long Employee_Salary=sc.nextLong();
		
		System.out.println("*****Employee Details*****");
		System.out.println("Employee Name: "+Employee_name);
		System.out.println("Employee ID: "+Employee_ID);
		System.out.println("Employee Salary: "+Employee_Salary);
	}
}
