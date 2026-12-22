package corejava.strings.assignment;

public class CountVowels {

	public static void main(String[] args) {
		String s = "Pavithra";
		int vowels=0,consonents=0;
		
		for(int i=0;i<s.length();i++){
			char ch=s.charAt(i);
			if(ch>='A' && ch<='Z' || ch>='a' && ch<='z' )
			if(ch=='a' || ch =='A' || ch =='e' || ch =='E' || ch =='i' || ch =='I' || ch =='o' || ch =='O' || ch =='u' || ch =='U') {
				vowels++;
			}else {
				consonents++;
			}
		}
		
		System.out.println("Vowels: "+vowels);
		System.out.println("Consonents: "+consonents);

	}

}
