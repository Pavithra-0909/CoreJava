package corejava.oop.classesandobjects.objectdemo;

public class CommandLine {

	public static void main(String[] args) {
		System.out.println("***Employee Details****");
		String name=args[0];
		int age=Integer.parseInt(args[1]);
	    double salary=Double.parseDouble(args[2]);
	    double annual_salary=salary*12;
	    System.out.println("Name= "+name);
	    System.out.println("Age= "+age);
	    System.out.println("Annual Salary= "+annual_salary);
	}
}
