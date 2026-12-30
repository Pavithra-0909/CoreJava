package corejava.dsa.crudoperations;
import java.util.Scanner;
import java.util.HashMap;

public class Client {

	public static void main(String[] args) {
		HashMap<Integer, Employee> database=new HashMap<>();
		int empId=100;
		
		while(true) {
			System.out.println("1. Add Employee");
			System.out.println("1. Update Employee");
			System.out.println("1. Get Employee By ID");
			System.out.println("1. Delete Employee");
			System.out.println("1. Get All Employees");

			Scanner sc=new Scanner(System.in);
			int option=sc.nextInt();
			
			switch(option) {
			
			
			case 3:
				System.out.println("Enter Employee Id to get Details:");
				int empId2=sc.nextInt();
				Employee fetchEmp=database.get(empId2);
				System.out.println("");
			
			
			
			}
			
			
			
			
			
			
			
			
			
			
			

			
		}

	}

}
