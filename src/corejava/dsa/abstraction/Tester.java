package corejava.dsa.abstraction;

public class Tester extends Employee{
	public Tester(int empId, String empName, int empSal) {
		super(empId, empName, empSal);
	}

	public void work() {
		System.out.println("Hi, I'm a Tester!\nI test the errors in the projects.");
	}
	
	@Override
	public void display() {
		super.display();
	}
}
