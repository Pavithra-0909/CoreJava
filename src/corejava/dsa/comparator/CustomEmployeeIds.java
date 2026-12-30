package corejava.dsa.comparator;
import java.util.*;

public class CustomEmployeeIds {

	public static void main(String[] args) {
		ArrayList<Employee> al=new ArrayList<Employee>();
		al.add(new Employee(123,"Pavithra"));
		al.add(new Employee(890,"Arnav"));
		al.add(new Employee(564,"Arnavi"));
		al.add(new Employee(762,"Avi"));
		
		System.out.println(al);
		
		Comparator<Employee> cemp
		=(e1,e2)->(e1.empId<e2.empId)?1:(e1.empId>e2.empId)?-1:0;
		
		Collections.sort(al,cemp);
		System.out.println(al);

	}
}
