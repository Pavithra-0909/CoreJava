package corejava.fundamentals.operators.logicaloperators;
import java.util.Scanner;
public class GradeCalculator {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter marks: ");
		int marks=sc.nextInt();
		String result=(marks<=100 && marks>=90 )?"A":(marks<90 && marks>=75 )?"B":(marks <75 && marks>=60)?"C":(marks<60 && marks>=35)?"D":"Fail";
		System.out.println("Grade: "+result);
        sc.close();
	}

}
