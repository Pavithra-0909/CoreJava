package corejava.assignments.exceptionhandling.passwordlengthvalidation;

public class InvalidPasswordLengthException extends RuntimeException{
	InvalidPasswordLengthException(String message){
		super(message);
	}
}
