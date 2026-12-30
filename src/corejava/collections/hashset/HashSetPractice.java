package corejava.collections.hashset;
import java.util.*;

public class HashSetPractice{
	public static void main(String[] args) {
		HashSet<Integer> hs = new HashSet<Integer>();
		hs.add(10);
		hs.add(20);
		hs.add(30);
		hs.add(40);
		hs.add(50);
		
		System.out.println(hs.size());
		System.out.println(hs);
		Collections.max(hs);
			
		List<Integer> list=new ArrayList<Integer>(hs);
		Collections.sort(list);  //Cannot compare null values , if compared leads to Null POinter exception
		System.out.println(list);
		
		LinkedHashSet<Integer> lhs = new LinkedHashSet<Integer>(list);  //convert list to Linkedhashset for sorting operations
		lhs.add(60);
		System.out.println(list);
		
	}
}