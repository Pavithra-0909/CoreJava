package corejava.collectionspractice;
import java.util.*;

public class ListDemo {
	
	public static void main(String[] args) {
		List<Integer> list=new ArrayList<>();
		
		list.add(1);
		list.add(3);
		list.add(5);
		list.add(7);
		list.add(9);
		list.add(null);
		list.add(null);
		
		System.out.println(list);
		
		list.set(6, 13); //Replace objects
		System.out.println(list);
		
		
		System.out.println(list.isEmpty()); //checks if list is empty
		System.out.println(list.contains(7));
		
		
		List<Integer> list2=new ArrayList<>();
		System.out.println(list2);
		list2.addAll(list);
		list2.add(15);
		System.out.println(list2);
		list2.remove(5);  //remove object by taking the index as parameter
		System.out.println(list2);
		
		System.out.println(list2.containsAll(list));  
		System.out.println(list.removeAll(list2));  
		
		list.clear(); //removes all the objects
		System.out.println(list);
		System.out.println(list2);
		
		Integer[] arr = list2.toArray(new Integer[0]); //Convert collection to Array
		
	}

}
