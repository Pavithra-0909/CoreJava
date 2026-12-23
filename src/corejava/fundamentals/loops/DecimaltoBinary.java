package corejava.fundamentals.loops;
import java.util.Scanner;
public class DecimaltoBinary {
	public static void main(String[] args) {
		 Scanner sc=new Scanner(System.in);
	        System.out.print("Enter decimal number: ");
	        int num=sc.nextInt();
	        int binary=0;
	        int place=1;
	        while(num>0) {
	            int rem=num%2;
	            binary=binary+rem*place;
	            place=place*10;
	            num=num/2;
	        }
	        int rev=0;
	        while(binary>0) {
	            int rem=binary%10;
	            rev=rev*10+rem;
	            binary=binary/10;
	        }
	        System.out.println("Binary: " + rev);
            sc.close();
	}

}
