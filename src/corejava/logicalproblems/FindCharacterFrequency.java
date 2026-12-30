package corejava.logicalproblems;
import java.util.*;

public class FindCharacterFrequency {

	public static void main(String[] args) {
		String s1="Pavithra";
		System.out.println("Given Word: "+s1);
		Map<Character,Integer> m = new HashMap<>();
		
		for(int i=0;i<s1.length();i++) {
			char ch=s1.charAt(i);
			
			/*if(m.containsKey(ch)) {     //To check the value is present in map or  using if-else
				m.put(ch, m.get(ch)+1);
			}else {
				m.put(ch, 1);
			}	  
			*/
			m.put(ch,m.getOrDefault(ch,0)+1);   //To check the value is present in map or  using getOrDefault
		}
		
		System.out.println("Character Frequency in given word: "+m);
	}
}
