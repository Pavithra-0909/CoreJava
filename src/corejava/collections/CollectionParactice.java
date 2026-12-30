package corejava.collections;
import java.util.*;

public class CollectionParactice {

	public static void main(String[] args) {
		Collection<String> students= new ArrayList<>();
		students.add("Pavithra");
		students.add("Arjun");
		students.add("Reena");
		students.add("Avi");
		students.add("Madhu");
		
		System.out.println("Students: "+students);
		System.out.println("Number of Students: "+students.size());
		students.remove("Madhu");
		System.out.println("After Removal of one Student: "+students);
		System.out.println("Contains Arjun: "+students.contains("Arjun"));
		System.out.println("Empty List: "+students.isEmpty());
		students.clear();
		System.out.println("After Clearing the list: "+students);
	}

}
