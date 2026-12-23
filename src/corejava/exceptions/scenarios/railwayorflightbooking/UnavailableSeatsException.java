package corejava.exceptions.scenarios.railwayorflightbooking;

public class UnavailableSeatsException extends RuntimeException{
	UnavailableSeatsException(String message){
		super(message);
	}

}
