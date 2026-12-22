package corejava.strings.assignment;

public class ReplacingSubstrings {
	public static void main(String[] args) {
		String s = "java development";
		
		StringBuilder sb = new StringBuilder(s);
		System.out.println(sb.insert(0, "core"));
		
	}

}
