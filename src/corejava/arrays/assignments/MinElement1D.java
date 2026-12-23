package corejava.arrays.assignments;

public class MinElement1D {

	public static void main(String[] args) {
		int[] arr= {10,16,40,64,90,78,56};
		int min=arr[0];
		for(int i=1;i<arr.length;i++) {
			if(arr[i]<min) {
				min=arr[i];
			}
		}
       System.out.println("Min: "+min);

	}

}
