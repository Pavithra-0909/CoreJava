package corejava.oop.constructors.practice.constructorchaining;
import java.util.Scanner;

public class Employee {

    int employeeId;
    String employeeName;
    String department;
    double basicSalary;
    int experience;

    // No-argument constructor
    public Employee() {
        this(0, null);
    }

    // Two-parameter constructor
    public Employee(int employeeId, String employeeName) {
        this(employeeId, employeeName, null, 0.0);
    }

    // Four-parameter constructor
    public Employee(int employeeId, String employeeName,String department, double basicSalary) {
        this(employeeId, employeeName, department, basicSalary,0);
    }

    // Five-parameter constructor
    public Employee(int employeeId, String employeeName,String department, double basicSalary, int experience) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.department = department;
        this.basicSalary = basicSalary;
        this.experience = experience;
    }

    // Copy constructor
    public Employee(Employee e) {
        this(e.employeeId, e.employeeName, e.department,
             e.basicSalary, e.experience);
    }

    public double calculateBonus() {

        if (experience >= 10) {
            return basicSalary * 0.20;
        } else if (experience >= 5) {
            return basicSalary * 0.10;
        } else {
            return basicSalary * 0.05;
        }
    }

    public double calculateTotalSalary() {
        return basicSalary + calculateBonus();
    }

    public void displayDetails() {

        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Department: " + department);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("Experience: " + experience);
        System.out.println("Bonus: " + calculateBonus());
        System.out.println("Total Salary: " + calculateTotalSalary());

        System.out.println("-------------------------");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        System.out.print("Enter Basic Salary: ");
        double salary = sc.nextDouble();

        System.out.print("Enter Experience: ");
        int experience = sc.nextInt();

        
        Employee e1 = new Employee(id, name, department, salary, experience);


        Employee e2 = new Employee(e1);

        e1.basicSalary = 60000;

        System.out.println("\nOriginal Employee:");
        e1.displayDetails();

        System.out.println("Copied Employee:");
        e2.displayDetails();

        sc.close();
    }
}
