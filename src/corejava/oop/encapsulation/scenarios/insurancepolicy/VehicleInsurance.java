package corejava.oop.encapsulation.scenarios.insurancepolicy;

public class VehicleInsurance extends InsurancePolicy{
	
	private static final double VEHICLERISKCHARGE=3500;
	public VehicleInsurance(int policyId, String customerName, double basePremium) {
		super(policyId, customerName, basePremium);
	}
	
	@Override
	public double calculatePremium() {
		double finalPremium;
		finalPremium=getBasePremium()+VEHICLERISKCHARGE;
		return finalPremium;
	}
	
	@Override
	public void displayDetails() {
		super.displayDetails();
		System.out.println("Final Premium: "+calculatePremium());
	}	
}
