package corejava.oop.encapsulation.scenarios.insurancepolicy;

public class LifeInsurance extends InsurancePolicy{
	private static final double LIFECOVERAGECHARGE=5000;
	public LifeInsurance(int policyId, String customerName, double basePremium) {
		super(policyId, customerName, basePremium);
	}
	
	@Override
	public double calculatePremium() {
		double finalPremium;
		finalPremium=getBasePremium()+LIFECOVERAGECHARGE;
		return finalPremium;
	}
	
	@Override
	public void displayDetails() {
		super.displayDetails();
		System.out.println("Final Premium: "+calculatePremium());
	}	

}
