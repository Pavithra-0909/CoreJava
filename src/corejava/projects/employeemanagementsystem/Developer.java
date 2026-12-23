package corejava.projects.employeemanagementsystem;

public class Developer extends Employee{
	String programmingLanguage;
	String projectName;
	
	public Developer(int employeeId,String employeeName,double salary,String programmingLanguage,String projectName) {
		super(employeeId,employeeName,salary);
		this.programmingLanguage=programmingLanguage;
		this.projectName=projectName;
	}
	
	public void displayDetails() {
		System.out.println("----- Developer Details -----\n");
		super.displayDetails();
		System.out.println("Programming Language : "+programmingLanguage);
		System.out.println("Project Name : "+projectName);		
	}
	

}
