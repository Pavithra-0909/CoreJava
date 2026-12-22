package corejava.arrays;
import java.util.Scanner;
public class CopyofArrays {

	public static void main(String[] args) {
		 Scanner sc=new Scanner(System.in);
	        System.out.print("Enter array size:");
	        int n=sc.nextInt();
	        int a[]=new int[n];
	        int b[]=new int[n];
	        System.out.println("Enter array elements:");
	        for(int i=0;i<n;i++) {
	            a[i]=sc.nextInt();
	        }
	        for(int i=0;i<n;i++) {
	            b[i]=a[i];
	        }
	        System.out.println("Copied array:");
	        for(int i=0;i<n;i++) {
	            System.out.print(b[i]+" ");
	        }
            sc.close();
	}

}
