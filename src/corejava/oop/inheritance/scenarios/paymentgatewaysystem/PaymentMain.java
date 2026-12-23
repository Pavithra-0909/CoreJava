package corejava.oop.inheritance.scenarios.paymentgatewaysystem;

public class PaymentMain {

	public static void main(String[] args) {
		Payment p1=new UPIPayment();
		Payment p2=new NetBankingPayment();
		Payment p3=new CreditCardPayment();
		
		p1.processPayment(5000);
		p2.processPayment(5000);
		p3.processPayment(5000);
	}

}
