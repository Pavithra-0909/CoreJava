package corejava.fundamentals.controlstatements.ifstatements;
import java.util.Scanner;
public class CollegeAdmissionSystem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Enterance exam Rank: ");
		long rank=sc.nextLong();
		System.out.print("Enter Intermediate Percentage: ");
		double percentage=sc.nextDouble();
		System.out.print("Enter Age:");
		int age=sc.nextInt();
		if(rank<=1000 && percentage>=75 && age>=17) {
			System.out.println("Admission Confirmed");
		}else {
			System.out.println("Admission Declined!\n1.Your rank must be above 1000\n2.Percentage must be 75% or above\n3.Age must be 17 or above");
		}
		sc.close();
	}
}
