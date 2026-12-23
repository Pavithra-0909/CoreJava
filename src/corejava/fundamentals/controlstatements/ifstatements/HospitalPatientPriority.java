package corejava.fundamentals.controlstatements.ifstatements;
import java.util.Scanner;
public class HospitalPatientPriority {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Patient's Age: ");
		int age=sc.nextInt();
		System.out.print("Enter Body Temperature: ");
		float body_temperature=sc.nextFloat();
		System.out.print("Enter Oxygen Level: ");
		int oxygen=sc.nextInt();
		
		if(oxygen<90) {
			System.out.println("Emergency!");
		}else {
			if(body_temperature>102 || age>60) {
				System.out.println("High Priority!");
			}else {
				System.out.println("Normal Priority.");
			}
		}
        sc.close();
	}

}
