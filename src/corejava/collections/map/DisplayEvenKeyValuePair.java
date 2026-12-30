package corejava.collections.map;
import java.util.*;
//To display even keys entries
public class DisplayEvenKeyValuePair {

	public static void main(String[] args) {
		HashMap<Integer,String> hm = new HashMap<Integer,String>();
		hm.put(1, "Pavithra");
		hm.put(2, "Arnav");
		hm.put(4, "Arnavi");
		hm.put(3, "Avi");
		System.out.println(hm);
		System.out.println("Even Key Value Pairs: ");
		for(Map.Entry<Integer, String> entry:hm.entrySet()) {     //To return all entries in map , Entry--->Gets keys and values
			if(entry.getKey()%2==0) {
			System.out.println(entry.getKey()+" : "+entry.getValue());
			}
		}
	}

}
