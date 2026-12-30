package corejava.collections.arraylist;
import java.util.*;

public class RemoveDuplicateStudents {

	public static void main(String[] args) {
		ArrayList<String> students=new ArrayList<String>();
		students.add("Pavithra");
		students.add("Arjun");
		students.add("Avi");
		students.add("Reena");
		students.add("Pavithra");
		System.out.println("Students List with Duplicate Names: "+students);
		
		ArrayList<String> uniqueStudents=new ArrayList<String>();
		for(String name:students) {
			if(!uniqueStudents.contains(name)) {
				uniqueStudents.add(name);
			}
		}
		System.out.println("Students without Duplicate Names: "+uniqueStudents);
	}

}
