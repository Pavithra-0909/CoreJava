package corejava.arrays;
import java.util.Scanner;
public class ColumnSum {

	public static void main(String[] args) {
		/*int[][] arr= {
				{10,20,30},
				{40,50,60},
		};
		
		for(int i=0;i<arr.length;i++) {
			int column_sum=0;
			for(int j=0;j<arr[i].length;j++) {
				column_sum=column_sum+arr[j][i];
				
			}
			System.out.println("Column "+(i+1)+" Sum="+column_sum);
		}*/

		Scanner sc=new Scanner(System.in);
		System.out.print("Enter row size: ");
		int row_size=sc.nextInt();
		System.out.print("Enter column size: ");
		int column_size=sc.nextInt();
        
		int[][] arr=new int[row_size][column_size];
		
		System.out.println("Enter elements: ");
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				arr[i][j]=sc.nextInt();
			}
		}
		
		for(int i=0;i<column_size;i++) {
			int column_sum=0;
			for(int j=0;j<row_size;j++) {
				column_sum=column_sum+arr[j][i];
				
			}
			System.out.println("Column "+(i+1)+" Sum="+column_sum);
		}
		
	}

}
