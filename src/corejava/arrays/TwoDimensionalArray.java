package corejava.arrays;
import java.util.Arrays;
import java.util.Scanner;
public class TwoDimensionalArray {

	public static void main(String[] args) {
		/*int[][] arr=new int[3][2];
		arr[0][0]=10;
		arr[0][1]=20;
		
		arr[1][0]=30;
		arr[1][1]=40;
		
		arr[2][0]=50;
		arr[2][1]=60;
		
		System.out.println(arr[0][0]);
		System.out.println(arr[0][1]);
		System.out.println(arr[1][0]);
		System.out.println(arr[1][1]);
		System.out.println(arr[2][0]);
		System.out.println(arr[2][1]);
		*/
		
		/*int[][] arr= {
				{10,20,30},
				{40,50,60}
		};
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
		*/
		
		int[][] marks= {
				{90,95,100},
				{80,75,60},
				{85,70,85}
		};
		
		for(int i=0;i<marks.length;i++) {
			int total_marks=0;
			for(int j=0;j<marks[i].length;j++) {
				total_marks=total_marks+marks[i][j];
			}
			System.out.println("Student "+(i+1)+" Total marks="+total_marks);

		}
		
		
	}

}
