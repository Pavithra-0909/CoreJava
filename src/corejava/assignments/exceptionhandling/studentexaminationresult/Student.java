package corejava.assignments.exceptionhandling.studentexaminationresult;

public class Student {
	public int studentId;
	public String studentName;
	public int marks1;
	public int marks2;
	public int marks3;
	int total;
	double percentage;
	
	
	public Student(int studentId,String studentName,int marks1,int marks2,int marks3){
		this.studentId=studentId;
		this.studentName=studentName;
		this.marks1=marks1;
		this.marks2=marks2;
		this.marks3=marks3;
	}
	
	public void validateMarks() {
		if(marks1<0 || marks1>100 || marks2<0 || marks2>100 || marks3<0 || marks3>100) {
		   throw new  InvalidMarksException("Error: Marks should be between 0 and 100!");			
		}
		System.out.println("Marks: "+marks1+", "+marks2+", "+marks3);
		 System.out.println();
	}
	
	public void calculateTotal() {
		total=marks1+marks2+marks3;
		System.out.println("Total Marks: "+total);
	}
	
	public void calculatePercentage() {
		percentage=(total/300.0)*100;
		System.out.printf("Percentage: %.2f%%%n", percentage);
	}
	
	public void checkResult() {
		if(marks1<35 || marks2<35 || marks3<35) {
			throw new FailException("Error: Student failed in one or more subjects!");
		}
		
	}
	
	public void displayDetails() {
		System.out.println("\nStudent ID: "+studentId);
		System.out.println("Student Name: "+studentName);
		validateMarks();
		checkResult();	
		calculateTotal();
		calculatePercentage();
		System.out.println("Result: PASS");
		
	}
	
	public static void main(String[] args) {
		Student s1=new Student(101,"Kumar",80,75,90);
		Student s2=new Student(102,"Ravi",80,25,90);
		Student s3=new Student(103,"Ravi",80,120,90);
		
		try {
		s1.displayDetails();
		
		}catch(RuntimeException e) {
			System.out.println(e.getMessage());
		}
		
		try {
			s2.displayDetails();
			
			}catch(RuntimeException e) {
				System.out.println(e.getMessage());
			}
		
		try {
			s3.displayDetails();	
			}catch(RuntimeException e) {
				System.out.println(e.getMessage());
			}
	
		
	}
	
	

}
