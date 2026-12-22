package corejava.dsa.abstraction.hospitalmanagementsystem;

public class InPatient extends Hospital {
	double scanningFee;
	
	public InPatient(int patientId, String patientName,String disease,double scanningFee) {
		super(patientId, patientName, disease);
		this.scanningFee=scanningFee;
	}
	
	@Override
	public double calculateBill() {
		double finalBill=consultationfee+scanningFee;
		return finalBill;
	}
	
	@Override
	public void displayPatientDetails() {
		super.displayPatientDetails();
		System.out.println("In Patient Bill: "+calculateBill()+"\n");
	}
}
