package corejava.fundamentals.loops;
import java.util.Scanner;
public class MultiplicationTable {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a number:");
		int num=sc.nextInt();
		System.out.println("Multiplication Table of "+num+":");
		for(int i=0;i<=10;i++) {
			int result=num*i;
			System.out.println(num+" x "+i+" = "+result);
		}
		sc.close();

	}

}
