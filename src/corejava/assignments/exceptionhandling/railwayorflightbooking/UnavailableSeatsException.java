package corejava.assignments.exceptionhandling.railwayorflightbooking;

public class UnavailableSeatsException extends RuntimeException{
	UnavailableSeatsException(String message){
		super(message);
	}

}
