package corejava.fundamentals.controlstatements.ifstatements;
import java.util.Scanner;
public class UniversityScholarship {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("****University Scholarship System****");
		System.out.print("Enter CGPA:");
		float cgpa=sc.nextFloat();
		System.out.print("Enter Attendance Percentage:");
		float attendance_percentage=sc.nextFloat();
		System.out.print("Enter Annual Family Income:");
		float family_income=sc.nextFloat();
		
			if(cgpa>=8.5 && cgpa<=10 && attendance_percentage>=85 && attendance_percentage<=100 && family_income<300000) {
				System.out.println("Scholarship Sanctioned!");
			}else {
				System.out.println("Scholarship Declined!");
				if(cgpa<8.5 || cgpa>10) {
				System.out.println("--->CGPA must be from 8.5-10.");
				}
				if(attendance_percentage<85 || attendance_percentage>100){
					System.out.println("--->Attendence Percentage must be from 85%-100%.");
				}
			    if(family_income>300000) {
			      System.out.println("--->Annual Family Income must be less than ₹3,00,000.");
			    }	
			    }    
        sc.close();
	}
}
