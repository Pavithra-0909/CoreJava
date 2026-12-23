package corejava.fundamentals.loops;
import java.util.Scanner;
public class EvenDigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number:");
        int num=sc.nextInt();
        int rev=0;
        while(num>0) {
            int rem=num%10;
            rev=rev*10+rem;
            num=num/10;
        }
        while(rev>0) {
            int rem=rev%10;
            if(rem%2==0) {
                System.out.print(rem+" ");
            }
            rev=rev/10;
        }
        sc.close();
	}

}
