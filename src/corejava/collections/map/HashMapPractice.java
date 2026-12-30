package corejava.collections.map;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class HashMapPractice {

	public static void main(String[] args) {
		HashMap<Integer,String> hm = new HashMap<Integer,String>();
		hm.put(1, "Pavi");
		hm.put(5, "Pavithra");
		hm.put(6, "Pavi");
		hm.put(2, "Avi");
		hm.put(4, "Arnavi");
		hm.put(3, "Arjun");
		hm.put(1, "Pavithra");  //If duplicate keys given the value in the old key gets replaced with the new key value
		hm.put(null, null);
		hm.put(null, "Reena"); //If try to add more than one nnull to keys them old null key value is replaced by new null key value
		
		System.out.println(hm);
		System.out.println(hm.containsKey(5)); //checks if key is present in map or not
		System.out.println(hm.containsValue("Pavi")); //checks if value is present in map or not
		
		hm.remove(6);
		System.out.println(hm);
		
		Set<Integer> keys=hm.keySet();
		System.out.println(keys);
		
		Collection<String> values=hm.values();
		System.out.println(values);
		
		System.out.println(hm.get(3));
		
		for(Integer key:keys) {                             //To get give key value pairs without entrySet
			System.out.println(key+": "+hm.get(key));
		}
		
		for(Map.Entry<Integer, String> entry:hm.entrySet()) {     //To return all entries in map , Entry--->Gets keys and values
			//System.out.println(entry);
			System.out.println(entry.getKey()+" : "+entry.getValue());
			
		}
		
	}

}



