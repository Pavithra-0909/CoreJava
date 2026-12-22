package corejava.dsa.arraylists;
import java.util.*;

public class HashMapDemo {

	public static void main(String[] args) {
		HashMap<Integer,String> hm=new HashMap();
		
		hm.put(123, "Pavithra");
		hm.put(456, "Gollapalli");
		hm.put(568, "Arnavi");
		hm.put(682, "Pallavi");
		hm.put(498, "Pavan");
		hm.put(null, null);
		hm.put(null, "Pavi");
		
		System.out.println(hm);
		System.out.println(hm.containsKey(985));
		//sysout
		
		

	}

}
