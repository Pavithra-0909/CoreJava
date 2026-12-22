package corejava.assignments.exceptionhandling.atmcardtransaction;

public class CardExpiryException extends RuntimeException{
	CardExpiryException(String message){
		super(message);
	}

}
