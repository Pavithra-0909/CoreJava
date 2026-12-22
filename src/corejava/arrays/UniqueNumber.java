package corejava.arrays;
import java.util.Scanner;
public class UniqueNumber {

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
        	int count=0;
        	for(int j=0;j<arr.length;j++) {
        		if(arr[i]==arr[j]) {
        			count++;
        		}
        	}
        			if(count==1) {
        				System.out.println("Unique number: "+arr[i]);
        			}
        }
        sc.close();
	}

}
