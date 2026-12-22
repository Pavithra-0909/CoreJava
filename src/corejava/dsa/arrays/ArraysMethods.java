package corejava.dsa.arrays;

import java.util.Arrays;

public class ArraysMethods {

	public static void main(String[] args) {
		int arr[]= {1,2,3,4,5};
		System.out.println(Arrays.toString(arr));
		
		int arr1[]= {6,9,5,7,8};
		System.out.println("Before sorting: "+Arrays.toString(arr1));
		Arrays.sort(arr1);
		System.out.println("After sorting: "+Arrays.toString(arr1));
		
		int a[]= {10,20,40,50};
		int b[]= {10,20,30,60};
		System.out.println("\nComparision of values: "+Arrays.equals(a,b));
		System.out.println("\nCompare: "+Arrays.compare(a,b));
		
		int arr3[]= {10,20,30,40,50};
		int search=Arrays.binarySearch(arr3, 30);
		System.out.println("\nIndex Search: "+search);
		
		int arr4[]=new int[5];
		System.out.println("\nBefore Filling "+Arrays.toString(arr4));
		Arrays.fill(arr4, 2770);
		System.out.println("After Filling "+Arrays.toString(arr4));
		
		int arr5[]= {10,20,30,40,50,60};
		System.out.println("\nBefore Copy"+Arrays.toString(arr5));
		int copy[]=Arrays.copyOf(arr5, 5);
		System.out.println("After Copy"+Arrays.toString(copy));
		
		int copy1[]=Arrays.copyOfRange(arr5, 0 , 9);
		System.out.println("\nAfter Copy Range"+Arrays.toString(copy1));
		
		

	}

}
