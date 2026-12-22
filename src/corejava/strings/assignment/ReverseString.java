package corejava.strings.assignment;

public class ReverseString {
	
	public static void reverseString(String s) {
		//StringBuilder sb=new StringBuilder(s);
		//System.out.println(sb.reverse());
		
		String reverse="";
		for(int i=0;i<s.length();i++) {
			reverse=s.charAt(i)+reverse;
		}
		
		System.out.println("Reverse: "+reverse);
		
	}

	public static void main(String[] args) {
		reverseString("Pavithra");
	}
}
