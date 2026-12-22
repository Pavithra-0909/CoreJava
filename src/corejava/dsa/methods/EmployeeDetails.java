package corejava.dsa.methods;

public class EmployeeDetails {
    public static void companyname() {
    	
    	System.out.println("Company Name: Microsoft");
    }
    
    public void displayemployeedetails() {
    	System.out.println("*****Employee Details*****");
    	System.out.println("Employee Name: Pavithra");
    	System.out.println("Employee ID:A25 ");
    	System.out.println("Employee Designation: Software Developer");
    }
    
    public double displayannualsalary(double salary) {
    	System.out.println("Employee Salary:"+salary);
    	return(salary*12);
    }
    
	public static void main(String[] args) {
		EmployeeDetails emp=new EmployeeDetails();
		emp.companyname();
		emp.displayemployeedetails();
	    System.out.println("Employee Annual Salary:"+emp.displayannualsalary(50000));
		

	}

}
