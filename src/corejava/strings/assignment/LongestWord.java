package corejava.strings.assignment;

public class LongestWord {

	public static void main(String[] args) {
		String s = "Hi my name is Pavithra Gollapalli";
		String[] words=s.split(" ");
		String longest="";
		
		for(int i=0;i<words.length;i++) {
			if(words[i].length()>longest.length()) {
				longest=words[i];
			}
		}
		System.out.println("Longest Word: "+longest);

	}

}
