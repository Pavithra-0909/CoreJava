package corejava.arrays.assignments;
import java.util.Scanner;
public class ReverseOrder {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter size of the array: ");
		int size=sc.nextInt();
		
		System.out.print("Enter elements of the array: ");
		int[] arr=new int[size];
		
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.println("Reverse Order of Given Array:");
		for(int i=arr.length-1;i>=0;i--) {
			System.out.print(arr[i] + " ");
			
		}
		sc.close();
	}

}
