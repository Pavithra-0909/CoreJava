package corejava.fundamentals.controlstatements.ifstatements;
import java.util.Scanner;
public class SmartDoorSecuritySystem {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Finger Print Matched? (true/false):");
		boolean fingerprint=sc.nextBoolean();
			
		if(fingerprint==true) {
			System.out.print("Face Recognized? (true/false):");
			boolean face=sc.nextBoolean();
			if(face==true) {
				System.out.print("Set a PIN:");
				int set_pin=sc.nextInt();
				System.out.println("Fingerprint and Face Matched!\nEnter your PIN:");
				int pin=sc.nextInt();
				if(pin==set_pin) {
					System.out.println("Door Unlocked!");
				}else {
					System.out.println("Incorrect PIN!");
				}
			}else {
				System.out.println("Face not recognized!");
			}
		}else {
			System.out.println("Fingerprint did not match!");
		}  
		sc.close();
	}

}
