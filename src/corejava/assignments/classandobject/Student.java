package corejava.assignments.classandobject;

public class Student {
	int id;
    String name;
    String course;
    
    
    static {
	   System.out.println("Student Management System Started");
	    System.out.println();
	   
     }
    
     {

    	System.out.println("Student Object Created");
    	
     }
    
	public static void main(String[] args) {
		Student s1=new Student();
		Student s2=new Student();
		
		s1.id=101;
		s1.name="Ravi";
		s1.course="Java";
		
		
		s2.id=102;
		s2.name="Priya";
		s2.course="Python";
		
		
		System.out.println("\nStudent 1");
		System.out.println("ID: "+s1.id);
		System.out.println("Name: "+s1.name);
		System.out.println("Course: "+s1.course);
		
		System.out.println("\nStudent 2");
		System.out.println("ID: "+s2.id);
		System.out.println("Name: "+s2.name);
		System.out.println("Course: "+s2.course);
	}
}
