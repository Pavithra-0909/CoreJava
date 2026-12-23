package corejava.fundamentals.controlstatements;
import java.util.Scanner;
public class Swapping {

	public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter First number: ");
        int a=sc.nextInt();
        System.out.print("Enter Second number: ");
        int b=sc.nextInt();
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("After Swapping:");
        System.out.println("First number= "+a);
        System.out.println("Second number= "+b);
	}
}
