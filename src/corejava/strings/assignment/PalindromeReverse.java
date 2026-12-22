package corejava.strings.assignment;

public class PalindromeReverse {
	public static void main(String[] args) {
		String s = "PAVI";
		String rev="";
		
		for(int i=s.length()-1;i>=0;i--) {
			char ch=s.charAt(i);
			rev=rev+ch;
		}
		if(s.equalsIgnoreCase(rev)) {
			System.out.println(s+" is a Palindrome");
		}else {
			System.out.println(s+" is not a Palindrome");
		}
	}

}
