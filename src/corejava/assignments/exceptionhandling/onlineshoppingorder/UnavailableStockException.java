package corejava.assignments.exceptionhandling.onlineshoppingorder;

public class UnavailableStockException extends RuntimeException{
	UnavailableStockException(String message){
		super(message);
	}

}
