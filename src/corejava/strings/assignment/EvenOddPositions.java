package corejava.strings.assignment;

public class EvenOddPositions {

	public static void main(String[] args) {
		String s= "PAVITHRA";
		System.out.print("Even Positions: ");
		for(int i=0;i<s.length();i=i+2) {
			System.out.print(s.charAt(i)+" ");
		}
		System.out.print("\nOdd positions: ");
		for(int i=1;i<s.length();i=i+2) {
			System.out.print(s.charAt(i)+" ");		
		}		
	}

}
