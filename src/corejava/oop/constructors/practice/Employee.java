package corejava.oop.constructors.practice;

public class Employee {
    int employeeId;
    String employeeName;
    double basicSalary;
    int experience;
    
    public Employee() {
    	employeeId=0;
        employeeName=null;
        basicSalary=0.0;
        experience=0;
    }
    
    public Employee(int employeeId,String employeeName) {
    	this.employeeId=employeeId;
    	this.employeeName=employeeName;
    }
    
    public Employee(int employeeId,String employeeName,double basicSalary,int experience) {
    	this.employeeId=employeeId;
    	this.employeeName=employeeName;
    	this.basicSalary=basicSalary;
    	this.experience=experience;
    }
    
    public Employee(Employee e2) {
    	this.employeeId=e2.employeeId;
    	this.employeeName=e2.employeeName;
    	this.basicSalary=e2.basicSalary;
    	this.experience=e2.experience;
    }
    
    public double calculateBonus() {
    	double bonus;
    	if(experience>=10) {
    		bonus=basicSalary*20/100;
    	}else if(experience>=5) {
    		bonus=basicSalary*10/100;
    	}else {
    		bonus=basicSalary*5/100;
    	}
    	return bonus;
    }
    
    public double calculateTotalSalary() {
    	double totalSalary;
    	double bonus= calculateBonus();
    	totalSalary=basicSalary+bonus;
    	return totalSalary;
    }
    
    public void displayEmployeeDetails() {
    	System.out.println("\nEmployee ID: "+employeeId);
    	System.out.println("Employee Name: "+employeeName);
    	System.out.println("Basic Salary: "+basicSalary);
    	System.out.println("Experience: "+experience);
    	System.out.println("Bonus: "+calculateBonus());
    	System.out.println("Total Salary: "+calculateTotalSalary());
    }
	public static void main(String[] args) {
		Employee e=new Employee();
		Employee e1=new Employee(101,"Pavithra");
		Employee e2=new Employee(101,"Pavithra",50000,10);
		Employee e3=new Employee(e2);
		
		e.displayEmployeeDetails();		
		e1.displayEmployeeDetails();
		e2.displayEmployeeDetails();
		e3.displayEmployeeDetails();
		
		e2.basicSalary=60000;
		
		System.out.println("\nAfter Basic Salary Updates");
		e2.displayEmployeeDetails();
		e3.displayEmployeeDetails();
	
	}

}
