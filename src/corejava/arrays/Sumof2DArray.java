package corejava.arrays;

public class Sumof2DArray {

	public static void main(String[] args) {
		int[][] arr= {
				{10,20},
				{30,40},
				{50,60},
				{70,80}
		};
		
		for(int i=0;i<arr.length;i++) {
			int sum=0;
			for(int j=0;j<arr[i].length;j++) {
				sum=sum+arr[i][j];
			}
			System.out.println("Row "+(i+1)+" Sum="+sum);
		}
		
	}

}
