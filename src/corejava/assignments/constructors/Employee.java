package corejava.assignments.constructors;

public class Employee {
    int empId;
    String empName;
    String department;
    int salary;

    Employee(int empId,String empName,String department,int salary){
        this.empId=empId;
        this.empName=empName;
        this.department=department;
        this.salary=salary;
    }

    void display() {
        System.out.println("Employee ID : "+empId);
        System.out.println("Name        : "+empName);
        System.out.println("Department  : "+department);
        System.out.println("Salary      : "+salary);
    }

    public static void main(String[] args) {
        Employee e1=new Employee(101,"Ravi","HR",35000);
        Employee e2=new Employee(102,"Priya","Developer",55000);
        Employee e3=new Employee(103,"Kiran","Testing",42000);

        e1.display();
        System.out.println();
        e2.display();
        System.out.println();
        e3.display();
    }
}

