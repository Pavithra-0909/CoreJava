package corejava.assignments.classandobject;

public class Employee {
    static String companyName="ABC Technologies";
    int empId;
    String empName;
    int salary;
    
    static{
    	
        System.out.println("Company Information Loaded\n");
    }
    
    {
    	 System.out.println("Employee Object Created");
    }
    
    
    
	public static void main(String[] args) {
		Employee e1=new Employee();
		Employee e2=new Employee();
		Employee e3=new Employee();
		
		
		e1.empId=101;
		e1.empName="Rahul";
		e1.salary=45000;
		
		
		e2.empId=102;
		e2.empName="Sneha";
		e2.salary=52000;
		
		
		e3.empId=101;
		e3.empName="Arjun";
		e3.salary=60000;
		
	    System.out.println();
		System.out.println(companyName);
		System.out.println("\nEmployee 1");
		System.out.println("ID: "+e1.empId);
		System.out.println("Name: "+e1.empName);
		System.out.println("Salary: "+e1.salary);
		System.out.println("\nEmployee 2");
		System.out.println("ID: "+e2.empId);
		System.out.println("Name: "+e2.empName);
		System.out.println("Salary: "+e2.salary);
		System.out.println("\nEmployee 3");
		System.out.println("ID: "+e3.empId);
		System.out.println("Name: "+e3.empName);
		System.out.println("Salary: "+e3.salary);
		
	}

}
