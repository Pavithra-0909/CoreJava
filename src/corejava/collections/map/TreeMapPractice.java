package corejava.collections.map;
import java.util.*;

public class TreeMapPractice {

	public static void main(String[] args) {
		TreeMap<Integer,String> tm = new TreeMap<Integer,String>();
		tm.put(1, "Pavi");
		tm.put(5, "Pavithra");
		tm.put(6, "Pavi");
		tm.put(2, "Avi");
		tm.put(4, "Arnavi");
		tm.put(3, "Arjun");
		tm.put(1, "Pavithra");  
		//tm.put(null, null);    //Doesn't allow null keys, because tree map follows sorting order, SO it cannot compare null values to other values so it throws Null POinter Exception
		tm.put(7,null);
		
		System.out.println(tm);
		
		for(Map.Entry<Integer, String> entry:tm.entrySet()) {     //To return all entries in map , Entry--->Gets keys and values
			System.out.println(entry.getKey()+" : "+entry.getValue());
		}
		
		
		HashMap<Integer,String> hm = new HashMap<Integer,String>(tm);
		
		System.out.println("Conversion of TreeMap to HashMap");
		System.out.println(hm);
		for(Map.Entry<Integer, String> entry:tm.entrySet()) {     //To return all entries in map , Entry--->Gets keys and values
			System.out.println(entry.getKey()+" : "+entry.getValue());
		}
		
	}
	

}
