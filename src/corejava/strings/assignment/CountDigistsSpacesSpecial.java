package corejava.strings.assignment;

public class CountDigistsSpacesSpecial {

	public static void main(String[] args) {
		String s = "Pavi@123 Pavithra Gollapalli";
		int digitCount=0,spaceCount=0,specialCount=0;
		
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			
			if(ch>='0' && ch<='9') {
				digitCount++;
			}else if(ch==' ') {
				spaceCount++;
			}else {
				if(!(ch>='A' && ch<='Z' || ch>='a' && ch<='z'))
				specialCount++;
			}
		}
		
		System.out.println("Digit Count: "+digitCount);
		System.out.println("Space Count: "+spaceCount);
		System.out.println("Special Count: "+specialCount);
	}

}
