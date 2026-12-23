package corejava.projects.employeemanagementsystem;

public class Tester extends Employee{
	String testingTool;
	String automationType;
	
	public Tester(int employeeId,String employeeName,double salary,String testingTool,String automationType) {
		super(employeeId,employeeName,salary);
		this.testingTool=testingTool;
		this.automationType=automationType;
	}
	
	public void displayDetails() {
		System.out.println("\n----- Tester Details -----\n");
		super.displayDetails();
		System.out.println("Testing Tool : "+testingTool);	
		System.out.println("Automation Type : "+automationType);	
	}

}
