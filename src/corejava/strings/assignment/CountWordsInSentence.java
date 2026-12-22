package corejava.strings.assignment;

public class CountWordsInSentence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "Hi My name is Pavithra";
		String[] words=s.split(" ");
		int count=words.length;
		System.out.println("Count of words: "+count);
		
	}

}
