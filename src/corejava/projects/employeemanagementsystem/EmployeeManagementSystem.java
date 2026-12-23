package corejava.projects.employeemanagementsystem;

public class EmployeeManagementSystem {

	public static void main(String[] args) {
		Developer dev = new Developer(201,"Anjali",65000,"Java","Online Banking System");
		Tester test = new Tester(202,"Kiran",55000,"Selenium","Hybrid Framework");
		dev.displayDetails();
		test.displayDetails();
	}
}
