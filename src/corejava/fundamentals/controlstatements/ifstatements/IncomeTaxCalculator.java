package corejava.fundamentals.controlstatements.ifstatements;
import java.util.Scanner;
public class IncomeTaxCalculator {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Annual Income: ");
		long annual_income=sc.nextLong();
		if(annual_income >=0  && annual_income <= 400000 ) {
			System.out.println("No Tax");
		}
		else if(annual_income >= 400001 && annual_income <= 800000 ) {
			System.out.println("5% Tax");
		}
		else if(annual_income >= 800001 && annual_income <= 1200000) {
			System.out.println("10% Tax");
		}
		else if(annual_income >= 1200001 && annual_income <= 2000000) {
			System.out.println("20% Tax");
		}
		else {
			System.out.println("30% Tax");
		}
		sc.close();
	}

}
