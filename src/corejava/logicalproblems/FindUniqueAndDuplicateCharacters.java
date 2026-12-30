package corejava.logicalproblems;
import java.util.*;

public class FindUniqueAndDuplicateCharacters {

	public static void main(String[] args) {
		String s="Hyderabad";
		System.out.println("Given Word: "+s);
		
		HashMap<Character,Integer> hm = new HashMap<Character,Integer>();
		
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);	
			hm.put(ch,hm.getOrDefault(ch,0)+1);
		}
		
		System.out.println("Unique Characters: ");
		for(char ch:hm.keySet()) {                 //Finding Unique Characters
			if(hm.get(ch)==1) {
				System.out.println(ch);
			}
		}
		
		System.out.println("Duplicate Characters: "); //Finding Duplicate Characters
		for(char ch:hm.keySet()) {
			if(hm.get(ch)>1) {
				System.out.println(ch);
			}
		}			
	}
}
