package corejava.collections.arraylist;
import java.util.*;

public class FindSecondLargestNumber {

	public static void main(String[] args) {
		ArrayList<Integer> al = new ArrayList<Integer>();
		al.add(10);
		al.add(20);
		al.add(100);
		al.add(150);
		al.add(90);
		
		System.out.println("Numbers: "+al);
		Collections.sort(al);
		
		System.out.println("Second Largest Number: "+al.get(al.size()-2));

	}

}
