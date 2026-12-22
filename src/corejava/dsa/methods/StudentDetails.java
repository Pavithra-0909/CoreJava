package corejava.dsa.methods;

public class StudentDetails {
	static String college_name="Anurag University";
    int student_id;
    String student_name;
    

    public StudentDetails() {
    	student_name="Pavithra";
    	student_id=25;
    	/*System.out.println("College name: "+college_name);
    	System.out.println("Student name: "+student_name);
		System.out.println("Student ID: "+student_id);
    	*/  	
    }
    
    public StudentDetails(double studentmarks) {
    	System.out.println("College name: "+college_name);
    	System.out.println("Student name: "+student_name);
		System.out.println("Student ID: "+student_id);
		System.out.println("Student marks: "+studentmarks);
	}
    
    
	public static void main(String[] args) {
		
		StudentDetails sd=new StudentDetails();
		StudentDetails sd1=new StudentDetails(95);
		//sd.studentdetails();
		//sd.studentmarks(95);
		
        
	}

}


/*public void studentdetails(){                                  //WITHOUT CONSTRUCTORS                            
System.out.println("College name: Anurag University");
System.out.println("Student name: Pavithra");
System.out.println("Student ID: 25");
}*/

/*public double studentmarks(double studentmarks) {              
return(studentmarks);
}*/

