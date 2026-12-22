package corejava.strings.assignment;

public class RemoveCharacter {
	public static void main(String[] args) {
		/*String s = "Pavithra";
		String result=s.replace("a", "");
		System.out.println(result);
		*/
		String s = "Pavithra";
		char remove='a';
		String result ="";
		
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch!=remove) {
				result=result+ch;
			}
		}
		System.out.println(result);
	}

	
}
