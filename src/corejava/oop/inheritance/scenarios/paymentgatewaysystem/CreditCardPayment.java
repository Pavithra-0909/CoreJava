package corejava.oop.inheritance.scenarios.paymentgatewaysystem;

public class CreditCardPayment extends Payment{
	
	@Override
	public void  processPayment(double amount) {
		System.out.println("Processing Credit Card Payment: "+amount);    
	}
	   
}
