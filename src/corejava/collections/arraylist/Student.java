package corejava.collections.arraylist;
import java.util.ArrayList;

public class Student {

	public static void main(String[] args) {
		ArrayList<String> students=new ArrayList<String>();
		students.add("Pavithra");
		students.add("Arjun");
		students.add("Reena");
		students.add("Arnav");
		students.add("Madhu");
		System.out.println("Students: "+students);
		
		students.set(0, "Pavithra Gollapalli");
		System.out.println("Students list after Name Update: "+students);
		students.remove(4);
		System.out.println("Students list after Student Removal: "+students);
		
		System.out.println("Total Students: "+students.size());
	}

}
