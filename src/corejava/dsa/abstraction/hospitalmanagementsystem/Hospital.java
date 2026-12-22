package corejava.dsa.abstraction.hospitalmanagementsystem;

public abstract class Hospital {
	int patientId;
	String patientName;
	String disease;
	final double consultationfee=500;
	
	public Hospital(int patientId, String patientName,String disease) {
		this.patientId=patientId;
		this.patientName=patientName;
		this.disease=disease;
	}
	
	public abstract double calculateBill();
	
	public void displayPatientDetails() {
		System.out.println("Patient Id: "+patientId);
		System.out.println("Patient Name: "+patientName);
		System.out.println("Disease: "+disease);	
	}
}
