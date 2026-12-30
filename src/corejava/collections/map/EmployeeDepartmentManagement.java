package corejava.collections.map;
import java.util.*;

public class EmployeeDepartmentManagement {

	public static void main(String[] args) {
		TreeMap<Employee,Integer> tm = new TreeMap<Employee,Integer>();
		tm.put(new Employee(1, "Pavithra",101),101);
		tm.put(new Employee(4, "Arnavi",102),102);
		tm.put(new Employee(2, "Avi",103),103);
		tm.put(new Employee(3, "Arnav",104),104);
		
		
		for(Map.Entry<Employee, Integer> entry:tm.entrySet()) {
		   System.out.println(entry);
		}
		

	}

}
