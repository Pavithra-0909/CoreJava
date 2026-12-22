package corejava.arrays.patterns;

public class AlphabetPattern {

	public static void main(String[] args) {
		System.out.println("Alphabet Pattern: A A A A B B B B C C C C");
         for(char row='A';row<='D';row++) {
        	 for(char column='A';column<='D';column++) {
        		 System.out.print(row+" ");
        	 }
        	 System.out.println();
         }
         System.out.println();
         System.out.println("Alphabet Pattern: A B C D A B C D A B C D");
         for(char row='A';row<='D';row++) {
        	 for(char column='A';column<='D';column++) {
        		 System.out.print(column+" ");
        	 }
        	 System.out.println();
         }
         
         System.out.println("Alphabet Pattern: D D D D C C C C B B B B A A A A");
         for(char row='D';row>='A';row--) {
        	 for(char column='D';column>='A';column--) {
        		 System.out.print(row+" ");
        	 }
        	 System.out.println();
         }
	}

}
