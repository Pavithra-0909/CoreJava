package corejava.fundamentals.operators.logicaloperators;
import java.util.Scanner;
public class StudentPassFail {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter Student Marks:");
        int marks = sc.nextInt();
        System.out.print("Enter Student Attendence:");
        int attendance = sc.nextInt();

        String result = marks >= 35 && attendance >= 75 ? "Pass" : "Fail";

        System.out.println(result);
        sc.close();
	}

}
