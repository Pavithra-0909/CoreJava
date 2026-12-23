package corejava.exceptions.scenarios.passwordlengthvalidation;

public class InvalidPasswordLengthException extends RuntimeException{
	InvalidPasswordLengthException(String message){
		super(message);
	}
}
