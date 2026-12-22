package corejava.assignments.exceptionhandling.studentattendancevalidation;

public class LowAttendanceException extends RuntimeException{
	LowAttendanceException(String message){
		super(message);
	}

}
