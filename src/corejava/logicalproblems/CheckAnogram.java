package corejava.logicalproblems;
import java.util.Arrays;

public class CheckAnogram {

	public static void main(String[] args) {
		String s1="silent";
		String s2="listen";
		
		if(s1.length()!=s2.length()) {
			System.out.println("Not Ananogram");
			return;
		}
		
		char ch1[]=s1.toCharArray();
		char ch2[]=s2.toCharArray();
		
		Arrays.sort(ch1);
		Arrays.sort(ch2);
		
		if(Arrays.equals(ch1, ch2)){
			System.out.println("Anogram");
		}else {
			System.out.println("Not Ananogram");
		}
	}

}
