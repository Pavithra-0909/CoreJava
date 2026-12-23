package corejava.fundamentals.loops;
import java.util.Scanner;

public class SmallestDigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc=new Scanner(System.in);
	        System.out.print("Enter a number:");
	        int num=sc.nextInt();
	        int smallest=9;
	        while(num>0) {
	            int rem=num%10;
	            if(rem<smallest) {
	                smallest=rem;
	            }
	            num=num/10;
	        }
	        System.out.println("Smallest digit: "+smallest);
            sc.close();
	}

}
