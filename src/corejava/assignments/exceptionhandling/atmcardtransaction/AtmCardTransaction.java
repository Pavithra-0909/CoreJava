package corejava.assignments.exceptionhandling.atmcardtransaction;

public class AtmCardTransaction {
	static String expiryDate="6/30";
	public static void checkExpiry(String currentDate) {
		if(currentDate.equals(currentDate)) {
			throw new CardExpiryException("Your Card Expired!");
		}
		System.out.println("Welcome to SBI!");
	}

	public static void main(String[] args) {
			/*try {
				//checkExpiry("")
			}*/

	}

}
