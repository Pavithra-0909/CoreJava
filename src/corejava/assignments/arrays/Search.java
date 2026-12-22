package corejava.assignments.arrays;
import java.util.Scanner;
public class Search {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc=new Scanner(System.in);
	        System.out.print("Enter array size:");
	        int n=sc.nextInt();
	        int a[]=new int[n];
	        System.out.println("Enter array elements:");
	        for(int i=0;i<n;i++) {
	            a[i]=sc.nextInt();
	        }
	        System.out.print("Enter element to search:");
	        int search=sc.nextInt();
	        int found=0;
	        for(int i=0;i<n;i++) {
	            if(a[i]==search) {
	                found=1;
	                break;
	            }
	        }
	        if(found==1) {
	            System.out.println("Element is present");
	        }
	        else {
	            System.out.println("Element is not present");
	        }
sc.close();
	}

}
