package corejava.arrays;
import java.util.Scanner;
public class EvenorOdd {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Size of array:");
		int size=sc.nextInt();
		
		System.out.print("Enter the elements of array:");
		int[] arr=new int[size];
		for(int i=0;i<arr.length;i++) 
		{
			arr[i]=sc.nextInt();
		}
		
		for(int i=0;i<arr.length;i++) 
		{
			if(arr[i]%2==0){
				System.out.println("Even number: "+arr[i]);
			}else {
				System.out.println("Odd number: "+arr[i]);
			}
		}
         sc.close();
	}

}
