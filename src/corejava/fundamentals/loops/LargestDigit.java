package corejava.fundamentals.loops;
import java.util.Scanner;
public class LargestDigit {

	public static void main(String[] args) {
		// TODO Auto-generated method 
		 Scanner sc=new Scanner(System.in);
	        System.out.print("Enter a number:");
	        int num=sc.nextInt();
	        int largest=0;
	        while(num>0) {
	            int rem=num%10;
	            if(rem>largest) {
	                largest=rem;
	            }
	            num=num/10;
	        }
	        System.out.println("Largest digit: "+largest);
            sc.close();
	}

}
