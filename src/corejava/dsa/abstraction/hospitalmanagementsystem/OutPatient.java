package corejava.dsa.abstraction.hospitalmanagementsystem;

public class OutPatient extends Hospital {
double scanFee;
double roomFee;
	
	public OutPatient(int patientId, String patientName,String disease, double scanFee, double roomFee) {
		super(patientId, patientName, disease);
		this.scanFee=scanFee;
		this.roomFee=roomFee;
	}
	
	@Override
	public double calculateBill() {
		double finalBill=consultationfee+scanFee+roomFee;
		return finalBill;
	}
	
	@Override
	public void displayPatientDetails() {
		super.displayPatientDetails();
		System.out.println("In Patient Bill: "+calculateBill()+"\n");
	}

}
