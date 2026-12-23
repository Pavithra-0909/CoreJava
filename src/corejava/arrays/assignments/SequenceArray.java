package corejava.arrays.assignments;

public class SequenceArray {

	public static void main(String[] args) {
	 int[] arr= {1,2,5,10,17};
	 for(int i=0;i<arr.length;i++){
		 System.out.print(arr[i]);
		 if(i<arr.length-1) {
			 System.out.print(",");
		 }
	 }
}
}
