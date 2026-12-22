package corejava.assignments.arrays;

public class SecondMIn1D {

	public static void main(String[] args) {
		int[] arr= {12,20,6,9,10};
		int min=arr[0];
		int secondmin=arr[1];
		
		for(int i=1;i<arr.length;i++) {
			if(arr[i]<min) {	
				secondmin=min;
				min=arr[i];		
			}else if(arr[i]>min && arr[i]<secondmin) {
				secondmin=arr[i];
			}
		}
		System.out.println("Min="+min);
		System.out.println("Second Min="+secondmin);

	}
	}


