package corejava.exceptions.scenarios.productinventorypractice;

public class ProductNotFoundException extends RuntimeException{
	ProductNotFoundException(String message){
		super(message);
	}

}
