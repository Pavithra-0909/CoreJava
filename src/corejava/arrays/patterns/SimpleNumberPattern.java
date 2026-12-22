package corejava.arrays.patterns;

public class SimpleNumberPattern {

	public static void main(String[] args) {
		System.out.println("Number Pattern: 1 1 1 1 2 2 2 2 3 3 3 3 4 4 4 4");
		for(int row=1;row<=4;row++) {
			for(int column=1;column<=4;column++) {
				System.out.print(row+" ");
			}
			System.out.println( );
		}
		System.out.println( );
		System.out.println("Number Pattern: 1 2 3 4 1 2 3 4 1 2 3 4");
		for(int row=1;row<=4;row++) {
			for(int column=1;column<=4;column++) {
				System.out.print(column+" ");
			}
			System.out.println( );
		}
		
		System.out.println("Number Pattern: 4 4 4 4 3 3 3 3 2 2 2 2 1 1 1 1");
		for(int row=4;row>=1;row--) {
			for(int column=1;column<=4;column++) {
				System.out.print(row+" ");
			}
			System.out.println( );
		}
		
		System.out.println("Number Pattern: 4 3 2 1 4 3 2 1 4 3 2 1 4 3 2 1");
		for(int row=4;row>=1;row--) {
			for(int column=1;column<=row;column++) {
				System.out.print(column +" ");
			}
			System.out.println( );
		}



	}

}
