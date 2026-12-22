package corejava.arrays.patterns;

public class SimpleStarPattern {

	public static void main(String[] args) {
		/*System.out.println("Star Pattern 4x4");
	for(int i=1;i<=4;i++) {                 //rows
		for(int j=1;j<=4;j++) {             //columns
			System.out.print("* ");
		}
		System.out.println();
	}
	System.out.println("Star Pattern * - - -   - * - -   - - * -   - - - *");
	for(int i=1;i<=4;i++) {
		for(int j=1;j<=4;j++) {
			if(i==j) {
				System.out.print("* ");			
				}else {
					System.out.print("- ");	
				}
		}
		System.out.println();	
	}
	
	 System.out.println("(Star Pattern * - - -*   - * - * -   - - * - -   * - - - *)");
	 for(int i=1;i<=5;i++) {
		 for(int j=1;j<=5;j++) {
			 if(i==j || i+j==6) {
				 System.out.print("* ");		
			 }else {
				 System.out.print("- ");	
			 }
		 }
		 System.out.println();
	 }
	 
	 System.out.println("Star Pattern * ** *** ****");
		for(int i=1;i<=4;i++) {                 //rows
			for(int j=1;j<=i;j++) {             //columns
				System.out.print("* ");
			}
			System.out.println();
		}
		
		System.out.println("Star Pattern **** *** ** *");
		for(int i=4;i>=1;i--) {                 //rows
			for(int j=1;j<=i;j++) {             //columns
				System.out.print("* ");
			}
			System.out.println();
		}
		
		System.out.println("Star Pattern **** *** ** *");
		for(int i=4;i>=1;i--) {                 //rows
			for(int j=1;j<=i;j++) {             //columns
				System.out.print("* ");
			}
			System.out.println();
		}
		*/
		System.out.println("Star Pattern **** *** ** *");
		for(int i=1;i<=4;i++) {                 //rows
			for(int j=2;j<=i;j++) {
				System.out.print(" ");
			}
			for(int k=4;k>=i;k--)
			{                                  //columns
				System.out.print("*");
			}
			System.out.println();
		}
		System.out.println();
		System.out.println("Star Pattern **** *** ** *");
		for(int i=1;i<=4;i++) {                 //rows
			for(int j=1;j<=4-i;j++) {
				System.out.print(" ");
			}
			for(int k=1;k<=i;k++)
			{                                  //columns
				System.out.print("*");
			}
			System.out.println();
		}
		
		System.out.println("Star Pattern **** *** ** *");
		for(int i=4;i>=1;i--) {                 //rows
			for(int j=3;j<=2-i;j++) {
				System.out.print(" ");
			}
			for(int k=4;k>=i;k--)
			{                                  //columns
				System.out.print("*");
			}
			System.out.println();
		}
		
		
		

	}

}
