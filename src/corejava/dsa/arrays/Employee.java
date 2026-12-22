package corejava.dsa.arrays;

public class Employee {
     int employeeId;
     String employeeName;
     
     public Employee(int employeeId,String employeeName) {
    	 this.employeeId=employeeId;
    	 this.employeeName=employeeName;
    	 }
     
     @Override
     public String toString() {
    	 return employeeId+" "+employeeName;
     }
     
	public static void main(String[] args) {
	 Employee e=new Employee(101,"Pavi");
	}

}
