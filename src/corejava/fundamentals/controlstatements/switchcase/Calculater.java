package corejava.fundamentals.controlstatements.switchcase;
import java.util.Scanner;
public class Calculater {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter First number: ");
		int first_number=sc.nextInt();
		System.out.print("Enter Second number: ");
        int second_number=sc.nextInt();
		System.out.print("Enter operator: ");
		char operator=sc.next().charAt(0);
		
		switch(operator) {
		case '+': 
			System.out.print("Addition Operation= "+(first_number+second_number));
		    break;
		case '-':  
			System.out.print("Subtraction Operation= "+(first_number-second_number));
		    break;
		case '*':  
			System.out.print("Multiplication Operation= "+(first_number*second_number));
		    break;
		case '/':  
			System.out.print("Division Operation= "+(first_number/second_number));
		    break;
		case '%':  
			System.out.print("Modulus Operation= "+(first_number%second_number));
		    break;
		default:
		    System.out.print("Invalid Operator");	
		}
        sc.close();
	}
}
