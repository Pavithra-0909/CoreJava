package corejava.strings.assignment;

public class FindingVowels {
	
	public static void findVowels(String s) {
		int count=0;
		/*String vowels="aeiouAEIOU";
		
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(vowels.indexOf(ch)!=-1) {
				count++;	
			}
		}*/
		
		char[] arr=s.toCharArray();
		for(int i=0;i<s.length();i++) {
			if(arr[i]=='a' || arr[i]=='e' || arr[i]=='i' ||  arr[i]=='o' || arr[i]=='u' || arr[i]=='A' || arr[i]=='E' || arr[i]=='I' || arr[i]=='O' || arr[i]=='U') {
				count++;
				
			}
		}
		System.out.println("Count: "+count);
		
	}
	

	public static void main(String[] args) {
		findVowels("zbcdgh");

	}

}
