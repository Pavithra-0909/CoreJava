package corejava.fundamentals.loops;
import java.util.Scanner;
public class ArmstrongNumber {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
	        System.out.print("Enter a number: ");
	        int num=sc.nextInt();
	        int temp=num;
	        int count=0;
	        while(temp>0){
	            count++;
	            temp=temp / 10;
	        }
	        temp=num;
	        int sum=0;
	        while(temp>0){
	            int rem=temp % 10;
	            int power=1;
	            for(int i=1;i<=count;i++) {
	                power=power*rem;
	            }
	            sum=sum+power;
	            temp=temp/10;
	        }
	        if(sum==num){
	            System.out.println("Armstrong Number");
	        }
	        else{
	            System.out.println("Not an Armstrong Number");
	        }
	        sc.close();
	}

}
