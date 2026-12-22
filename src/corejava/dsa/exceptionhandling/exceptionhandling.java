package corejava.dsa.exceptionhandling;

public class exceptionhandling {

	public static void main(String[] args) {
		try {
			int a=78/3;
			try {
				System.out.println("Started");
				int age=89/0;
			}catch(ArithmeticException e) {
				System.out.println("Don't enter denominator as 0");
			}
			
			try {
				int dr[]= new int[7];
				dr[7]=78;
			}catch(ArrayIndexOutOfBoundsException e) {
				System.out.println("Array is out of bound");
			}
		}
		catch(Exception e) {
			
		}

	}

}
