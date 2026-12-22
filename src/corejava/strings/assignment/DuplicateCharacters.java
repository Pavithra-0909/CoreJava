package corejava.strings.assignment;

public class DuplicateCharacters {

	public static void main(String[] args) {
		String s = "Pavithra";
		
	
		for(int i=0;i<s.length();i++) {
			boolean found=false;
			for(int j=0;j<i;j++) {
				if(s.charAt(i)==s.charAt(j)) {
					found=true;
					break;
				}
			}
			
			if(!found) {
				for(int j=i+1;j<s.length();j++) {
					if(s.charAt(i)==s.charAt(j)) 
					{
						System.out.println(s.charAt(i));
						break;
					}
				}
			}		
		}

	}

}
