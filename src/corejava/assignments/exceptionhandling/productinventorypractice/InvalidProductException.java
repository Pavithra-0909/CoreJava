package corejava.assignments.exceptionhandling.productinventorypractice;

public class InvalidProductException extends RuntimeException{
	InvalidProductException(String message){
		super(message);
	}

}
