package corejava.strings.assignment;

public class CharacterFrequency {

	public static void main(String[] args) {
		String s = "PAVITHRA";
		char target='A';
		int count=0;
		
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch==target) {
				count++;
			}
		}
		System.out.println("Count: "+count);

	}

}
