package corejava.exceptions.scenarios.onlineshoppingorder;

public class UnavailableStockException extends RuntimeException{
	UnavailableStockException(String message){
		super(message);
	}

}
