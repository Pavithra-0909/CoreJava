package corejava.dsa.abstraction;

public class Developer extends Employee{

	public Developer(int empId, String empName, int empSal) {
		super(empId, empName, empSal);
	}

	public void work() {
		System.out.println("Hi, I'm a Developer!\nI work on Developing a Project/Product\n");
	}
	
	@Override
	public void display() {
		super.display();
	}
	
}
