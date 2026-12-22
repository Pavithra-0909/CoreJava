package corejava.dsa.abstraction;

public class Manager extends Employee{

	public Manager(int empId, String empName, int empSal) {
		super(empId, empName, empSal);
	}

	public void work() {
		System.out.println("Hi, I'm a Manager!\nI work on Updates on the Projects.\n");
	}
	
	@Override
	public void display() {
		super.display();
	}
}
