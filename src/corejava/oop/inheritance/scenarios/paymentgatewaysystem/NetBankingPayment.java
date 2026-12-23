package corejava.oop.inheritance.scenarios.paymentgatewaysystem;

public class NetBankingPayment extends Payment{
	
	@Override
	public void processPayment(double amount) {
		System.out.println("Processing Net Banking Payment: "+amount); 
    }
	
	   
	   
}
