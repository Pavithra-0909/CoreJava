package corejava.fundamentals.methods;

public class EmployeeDetails {
    int employeeId;
    String employeeName;
    double employeeSalary;
    double annualSalary;
    static String companyName;
    
    
    public EmployeeDetails(int employeeId,String employeeName,double employeeSalary) 
    {
    	this.employeeId=employeeId;
    	this.employeeName=employeeName;
    	this.employeeSalary=employeeSalary;
    	
    }
    public double calculateAnnualSalary() {
    	annualSalary=employeeSalary*12;
    	return annualSalary;
    }
    
    public static void displayCompanyName() {
    	System.out.println("Company Name: "+companyName);
    }
    
    public void displayEmployeeDetails() {
    	displayCompanyName();
    	System.out.println("\nEmployee Id: "+employeeId);
    	System.out.println("Employee Name: "+employeeName);
    	System.out.println("Employee Salary: "+employeeSalary);
    	System.out.println("Employee Annual Salary: "+calculateAnnualSalary());
    	
    }
	public static void main(String[] args) {
		EmployeeDetails emp1=new EmployeeDetails(101,"Arvi",100000);
		EmployeeDetails emp2=new EmployeeDetails(102,"Pavi",50000);
		EmployeeDetails emp3=new EmployeeDetails(103,"Arnavi",35000);
		System.out.println("*****Welcome to Employee Management System*****");
		emp1.displayEmployeeDetails();
		emp2.displayEmployeeDetails();
		emp3.displayEmployeeDetails();
	}

}
