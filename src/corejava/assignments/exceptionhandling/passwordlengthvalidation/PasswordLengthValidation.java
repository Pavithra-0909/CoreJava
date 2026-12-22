package corejava.assignments.exceptionhandling.passwordlengthvalidation;

public class PasswordLengthValidation {
	public static void validatePassword(String password) {
		if(password.length()<8) {
			throw new InvalidPasswordLengthException("Password must contain atleast 8 characters!");
		}
		System.out.println("Welcome to My World!");
	}
		
	public static void main(String[] args) {
		try {
		validatePassword("Pavithra@2770");
		}catch(RuntimeException e) {
			System.out.println(e.getMessage());
		}
	}

}
