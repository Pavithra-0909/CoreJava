package corejava.oop.encapsulation.scenarios.insurancepolicy;

public class HealthInsurance extends InsurancePolicy{
	
	private static final double MEDICALCOVERAGECHARGE=2000;
	public HealthInsurance(int policyId, String customerName, double basePremium) {
		super(policyId,customerName,basePremium);
	}
	
	@Override
	public double calculatePremium() {
		double finalPremium;
		finalPremium=getBasePremium()+MEDICALCOVERAGECHARGE;
		return finalPremium;
	}

	@Override
	public void displayDetails() {
		super.displayDetails();
		System.out.println("Final Premium: "+calculatePremium());
	}
}
