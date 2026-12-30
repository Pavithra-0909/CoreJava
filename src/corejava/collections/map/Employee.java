package corejava.collections.map;

public class Employee implements Comparable{
	private int empId;
	private String empName;
	private int deptId;
	
	public int getDeptId() {
		return deptId;
	}
	public void setDeptId(int deptId) {
		this.deptId = deptId;
	}
	public int getEmpId() {
		return empId;
	}
	public void setEmpId(int empId) {
		this.empId = empId;
	}
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	
	public Employee(int empId,String empName, int deptId) {
		this.empId=empId;
		this.empName=empName;
		this.deptId=deptId;
	}
	
	@Override
	public String toString() {
	    return "Employee [ID: " + empId
	            + ", Name: " + empName 
	            + ", Department ID: " + deptId
	            + "]";
	}
	@Override
	public int compareTo(Object id) {
		
		return this.empId-empId;
	}
	
	

}
