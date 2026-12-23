package corejava.projects.employeemanagementsystem;

public class Employee {
	private int employeeId;
	private String employeeName;
	private double salary;
	
	public Employee(int employeeId,String employeeName,double salary) {
		this.employeeId=employeeId;
		this.employeeName=employeeName;
		this.salary=salary;
	}
	
	public int getEmployeeId() {
		return employeeId;
	}
	
	public void setEmployeeID(int employeeId) {
		this.employeeId=employeeId;
	}
	
	public String getEmployeeName() {
		return employeeName;
	}
	
	public void setEmployeeName(String employeeName) {
		this.employeeName=employeeName;
	}
	
	public double getSalary() {
		return salary;
	}
	
	public void setSalary(double salary) {
		this.salary=salary;
	}
	
	public void displayDetails() {
		System.out.println("Employee ID : "+employeeId);
		System.out.println("Employee Name : "+employeeName);
		System.out.println("Employee Salary : "+salary);	
	}
}
