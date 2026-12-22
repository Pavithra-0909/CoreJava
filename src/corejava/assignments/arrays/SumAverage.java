package corejava.assignments.arrays;
import java.util.Scanner;
public class SumAverage {
	public static void main(String args[]) {
		 Scanner sc=new Scanner(System.in);
		 System.out.print("Enter size:");
		 int size=sc.nextInt();
		 System.out.print("Enter elements:");
		 int[] arr=new int[size];
		 int sum=0;
		 for(int i=0;i<size;i++) {
			 arr[i]=sc.nextInt();
			 sum=sum+arr[i];
		 }
		 double average=sum/size;
		 System.out.println("Sum="+sum);
	     System.out.println("Average="+average); 	 
}
}
