package corejava.strings.assignment;

public class CountVowelsConsonents {

	public static void main(String[] args) {
		String s = "education";
		int vowelCount=0,consonentCount=0;
		char[] vowels= {'a','e','i','o','u','A','E','I','O','U'};
		for(int i=0;i<s.length();i++) {
			char ch = s.charAt(i);
			if(ch==vowels[i]) {
				vowelCount++;
			}else {
				consonentCount++;
			}
		}
        System.out.println(vowelCount);
        System.out.println(consonentCount);
	}

}
