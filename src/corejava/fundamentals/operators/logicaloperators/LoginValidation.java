package corejava.fundamentals.operators.logicaloperators;
import java.util.Scanner;
public class LoginValidation {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter valid user status (true/false): ");
        boolean validUser = sc.nextBoolean();

        System.out.print("Enter valid password status (true/false): ");
        boolean validPassword = sc.nextBoolean();

        String result = validUser && validPassword ? "Login Successful" : "Login Failed";

        System.out.println("Result: " + result);
        sc.close();
	      
	}

}
