package corejava.oop.interfaces.paymentgatewayintegration;

public class PaymentMain {

	public static void main(String[] args) {
		Payment creditcard=new CreditCard();
		Payment upi=new UPI();
		Payment netbanking=new NetBanking();
		Payment paypal=new PayPal();
		
		creditcard.payment();
		upi.payment();
		netbanking.payment();
		paypal.payment();
				
	}

}
