package corejava.assignments.inheritance.paymentgatewaysystem;

public class UPIPayment extends Payment {
	@Override
	 public void processPayment(double amount) {
		System.out.println("Processing UPI Payment: "+amount); 
    }
	  
	   
}
