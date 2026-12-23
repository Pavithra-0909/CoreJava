package corejava.oop.inheritance.scenarios.paymentgatewaysystem;

public class UPIPayment extends Payment {
	@Override
	 public void processPayment(double amount) {
		System.out.println("Processing UPI Payment: "+amount); 
    }
	  
	   
}
