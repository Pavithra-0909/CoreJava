package corejava.fundamentals.controlstatements.ifstatements;
import java.util.Scanner;
public class CampusPlacementEligibility {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter CGPA:");
		float cgpa=sc.nextFloat();
		System.out.print("Enter number of backlogs:");
		int backlogs=sc.nextInt();
		
		if(backlogs!= 0) {
			System.out.println("Not Eligible");
		}else {
			if(cgpa>=7 && cgpa<=10) {
				System.out.print("Enter Communication Score: ");
				int communication_score=sc.nextInt();
				System.out.print("Enter Aptitude Score: ");
				int aptitude_score=sc.nextInt();
				if(communication_score>=50 && aptitude_score>=70) {
					System.out.println("Eligible for Placement");
				}else {
					System.out.println("Eligible for Written Test Only");
				}
			}else{
				System.out.println("Not Eligible");
			}
		}
		
sc.close();
	}

}
