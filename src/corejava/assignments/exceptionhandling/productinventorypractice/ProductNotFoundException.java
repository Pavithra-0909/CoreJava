package corejava.assignments.exceptionhandling.productinventorypractice;

public class ProductNotFoundException extends RuntimeException{
	ProductNotFoundException(String message){
		super(message);
	}

}
