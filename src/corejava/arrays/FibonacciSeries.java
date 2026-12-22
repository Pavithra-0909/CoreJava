package corejava.arrays;

import java.util.Scanner;

public class FibonacciSeries {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter a number for Fibonocci Series:");
		int number=sc.nextInt();
		
		int fibonacci_term1=0;
		int fibonacci_term2=1;
		int next_term;
		
		for(int i=1;i<=number;i++) {
			System.out.print(fibonacci_term1 + " ");
			next_term=fibonacci_term1 + fibonacci_term2;
			fibonacci_term1= fibonacci_term2;
			fibonacci_term2=next_term;
		}
		sc.close();
	}
}
