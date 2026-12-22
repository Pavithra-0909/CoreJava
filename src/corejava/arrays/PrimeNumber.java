package corejava.arrays;
import java.util.Scanner;
public class PrimeNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter size of the array: ");
		int size=sc.nextInt();
		
		System.out.print("Enter elements of the array: ");
		int[] arr=new int[size];
		
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		
		for(int i=0;i<arr.length;i++) {
			int count =0;
			for(int j=1;j<=arr[i];j++) {
				
				if(arr[i]%j==0) {
					count++;
				}
			}
			if(count==2)
			System.out.println("Prime number: "+arr[i]);
		}
		sc.close();
	}

}
