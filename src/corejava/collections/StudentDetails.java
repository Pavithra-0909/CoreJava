package corejava.collections;

public class StudentDetails implements Comparable<StudentDetails>{
	int studentId;
	String studentName;

	
	public StudentDetails(int studentId,String studentName) {
		this.studentId=studentId;
		this.studentName=studentName;
	}
	
	public int getStudentId() {
		return studentId;
	}
	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}
	public String getStudetName() {
		return studentName;
	}
	public void setStudetName(String studetName) {
		this.studentName = studetName;
	}
	
	@Override
	public String toString() {
		return "Student [ID=" + studentId + ",Name=" + studentName + "]";
	}
	
	@Override
	public int compareTo(StudentDetails s) {	
		return this.studentId-s.studentId;
	}
	
	/*@Override
	public int compare(StudentDetails s) {	
		return Integer.compare(this.studentId,studentId);
	}
	
	@Override
	public string compare(StudentDetails s){
	     return String.compare(this.studentName,studentName);
	
	*/
	
	
	
	
}
