package corejava.assignments.exceptionhandling.studentexaminationresult;

public class InvalidMarksException extends RuntimeException{
	InvalidMarksException(String message){
		super(message);
	}
}
