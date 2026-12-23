package corejava.fundamentals.controlstatements;
import java.util.Scanner;
public class GradeCalculator {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Student marks:");
		int marks=sc.nextInt();
		
		String grade=marks>=90 ?"A": marks>=75?"B":marks>=60?"C":marks>=35?"D":"Fail";
		 System.out.println("Grade: " + grade);

	}

}
