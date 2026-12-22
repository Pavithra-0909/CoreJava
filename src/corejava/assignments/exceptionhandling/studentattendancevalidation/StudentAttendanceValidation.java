package corejava.assignments.exceptionhandling.studentattendancevalidation;

public class StudentAttendanceValidation {
	public static void calculateAttendance(int attendance) {
		if(attendance<75) {
			throw new LowAttendanceException("Your Attendance must be more than 75% to write your Exams!");
		}
		System.out.println("You are Eligible to write Your Exam");
	}

	public static void main(String[] args) {
		try {
			calculateAttendance(74);
		}catch(RuntimeException e) {
			System.out.println(e.getMessage());
		}
		

	}

}
