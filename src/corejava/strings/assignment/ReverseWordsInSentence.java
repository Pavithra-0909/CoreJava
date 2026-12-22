package corejava.strings.assignment;

public class ReverseWordsInSentence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s ="Hi My name is Pavithra";
		String[] words=s.split(" ");
		
		/*for(int i=words.length-1;i>=0;i--) {
			System.out.print(words[i]+" ");
		}*/
		
		for(int i=0;i<words.length;i++) {
			for(int j=words[i].length()-1;j>=0;j--) {
				System.out.print(words[i].charAt(j));
			}
			System.out.print(" ");
		}
		
		

	}

}
