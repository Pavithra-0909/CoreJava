package corejava.strings.assignment;

public class StringPalindrome {
	
	
	public static void findStringPalindrome(String s) {
		
		StringBuilder sb = new StringBuilder(s);
		String revString = sb.toString();
		
	     if(revString.equalsIgnoreCase(s)){
	        System.out.println(s + " is a palindrome");
	      }else{
	        System.out.println(s + " is not a palindrome");
	      }	
	}

	public static void main(String[] args) {
		findStringPalindrome("Mom");

	}

}
