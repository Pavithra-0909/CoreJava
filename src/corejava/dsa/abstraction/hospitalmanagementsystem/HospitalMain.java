package corejava.dsa.abstraction.hospitalmanagementsystem;

public class HospitalMain {

	public static void main(String[] args) {
		Hospital inPatient= new InPatient(1,"Pavithra","Fever",2000);
		Hospital outPatient= new OutPatient(2,"Riya","Cancer",5000,10000);
		
		inPatient.displayPatientDetails();
		inPatient.calculateBill();
		
		outPatient.displayPatientDetails();
		outPatient.calculateBill();
		
	}

}
