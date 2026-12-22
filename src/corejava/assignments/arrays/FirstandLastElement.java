package corejava.assignments.arrays;
import java.util.Scanner;
public class FirstandLastElement {
 public static void main(String args[]) {
	 Scanner sc=new Scanner(System.in);
	 System.out.print("Enter size:");
	 int size=sc.nextInt();
	 System.out.print("Enter elements:");
	 int[] arr=new int[size];
	 for(int i=0;i<size;i++) {
		 arr[i]=sc.nextInt();
	 }
	 
	System.out.println("First element="+arr[0]);
	System.out.println("Last element="+arr[size-1]); 
	 sc.close();
 }
}
