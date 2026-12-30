package corejava.collections.arraylist;
import java.util.*;

public class EmployeeSecondHighestSalary {

	public static void main(String[] args) {
		ArrayList<Double> sal = new ArrayList<Double>();
		sal.add(50000.0);
		sal.add(25000.0);
		sal.add(45000.0);
		sal.add(65000.0);
		
		System.out.println("Employee Salaries: "+sal);
		Collections.sort(sal);
		
		System.out.println("Highest Employee Salary: "+sal.get(sal.size()-1));
		System.out.println("Second Highest Employee Salary: "+sal.get(sal.size()-2));
	}
}
