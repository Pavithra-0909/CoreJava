package corejava.assignments.exceptionhandling.productinventorypractice;

public class InsufficientStockException extends Exception{
	InsufficientStockException(String message){
		super(message);
	}

}
