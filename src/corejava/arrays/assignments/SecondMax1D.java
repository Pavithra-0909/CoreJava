package corejava.arrays.assignments;

public class SecondMax1D {

	public static void main(String[] args) {
		int[] arr= {12,20,6,9,10};
		int max=arr[0];
		int secondmax=arr[1];
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>max) {
				secondmax=max;
				max=arr[i];
			}else if(arr[i]<max && arr[i]>secondmax) {
				secondmax=arr[i];
			}
			System.out.print(arr[i]+" ");
		}
		System.out.println();
		System.out.println("Max="+max);
		System.out.println("Second max="+secondmax);
	}

}
