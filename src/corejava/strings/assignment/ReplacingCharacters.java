package corejava.strings.assignment;

public class ReplacingCharacters {
	public static void replaceCharacters(String s) {
		 s = s.replace('e', 'a');
		 System.out.println(s);
		
	}
	public static void main(String[] args) {
		replaceCharacters("java development");
	}

}
