package corejava.fundamentals.controlstatements.switchcase;
import java.util.Scanner;
public class GradeDescription {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Grade: ");
		char grade=sc.next().charAt(0);
		switch(grade) {
		case 'A','a':
			System.out.println("Excellent");
		    break;
		case 'B','b':
			System.out.println("Very Good");
		    break;
		case 'C','c':
			System.out.println("Good");
		    break;
		case 'D','d':
			System.out.println("Needs Improvement");
		    break;
		case 'F','f':
			System.out.println("Fail");
		    break;
	    default:
	    	System.out.println("Invalid Grade");
		}
        sc.close();
	}

}
