package corejava.oop.encapsulation.scenarios.insurancepolicy;

public abstract class InsurancePolicy {
	private int policyId;
	private String customerName;
	private double basePremium;
	
	public InsurancePolicy(int policyId, String customerName, double basePremium) {
		this.policyId=policyId;
		this.customerName=customerName;
		this.basePremium=basePremium;
	}
	
	public int getPolicyId() {
		return policyId;
	}
	
	public void setPolicyId(int policyId) {
		this.policyId=policyId;
	}
	
	public String getCustomerName() {
		return customerName;
	}
	
	public void setCustomerName(String customerName) {
		this.customerName=customerName;
	}
	
	public double getBasePremium() {
		return basePremium;
	}
	
	public void setBasePremium(double basePremium) {
		this.basePremium=basePremium;
	}
	
	
	public void displayDetails() {
		System.out.println("Policy ID: "+policyId);
		System.out.println("Customer Name: "+customerName);
		System.out.println("Base Premium: "+basePremium);
	}
	
	public abstract double calculatePremium();

}
