package corejava.collections;
import java.util.*;

public class StudentList {

	public static void main(String[] args) {
		List<StudentDetails> list=new ArrayList<StudentDetails>();
		
		list.add(new StudentDetails(106,"Pavithra"));
		list.add(new StudentDetails(105,"Pavi"));
		list.add(new StudentDetails(101,"Pavithra Gollapalli"));
	    list.add(new StudentDetails(104, "Arjun"));
		
		System.out.println("Student Details : "+list);
		
		Collections.sort(list);
		System.out.println("Asscending order of Student Details Based on Student ID: "+list);
		
		Collections.reverse(list);
		System.out.println("Descending odder of Student Details Based on Student ID: "+list);		
	}

}
