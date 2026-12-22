package corejava.dsa.abstraction;

public abstract class Employee {
	int empId;
	String empName;
	int empSal;
	
	public Employee(int empId,String empName,int empSal) {
		this.empId=empId;
		this.empName=empName;
		this.empSal=empSal;
	}
	
	public void display() {
		System.out.println("Employee ID: "+empId);
		System.out.println("Employee Name: "+empName);
		System.out.println("Employee Salary: "+empSal);
	}
	
	public abstract void work();
}
