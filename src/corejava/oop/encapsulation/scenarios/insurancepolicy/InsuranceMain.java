package corejava.oop.encapsulation.scenarios.insurancepolicy;

public class InsuranceMain {

	public static void main(String[] args) {
		InsurancePolicy[] ip= new InsurancePolicy[3];
		
		ip[0] = new HealthInsurance(101,"Pavithra",10000);
		ip[1] = new VehicleInsurance(102,"Pavithra",15000);
		ip[2] = new LifeInsurance(103,"Pavithra",20000);
		
		for(int i=0;i<ip.length;i++) {
			
			System.out.println("\nInsurance Policy "+(i+1));
			
			ip[i].displayDetails();		
		}

	}

}
