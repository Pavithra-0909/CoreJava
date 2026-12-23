package corejava.fundamentals.controlstatements.ifstatements;
import java.util.Scanner;

public class EmployeePerformanceEvaluation {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("****Employee Performance Evaluation");
		System.out.print("Enter Employee Score from 0-100:");
		int score=sc.nextInt();
		
		if(score>=0 && score<=100) {
			
		if(score>=90 && score<=100) {
			System.out.println("Outstanding");
		}
		if(score>=80 && score<=89) {
			System.out.println("Excellent");
		}
		if(score>=70 && score<=79) {
			System.out.println("Good");
		}
		if(score>=60 && score<=69) {
			System.out.println("Average");
		}
		if(score<60) {
			System.out.println("Needs Improvement");
		}
		
		}else {
			System.out.println("Invalid Score!");
		}		
		sc.close();
	}

}
