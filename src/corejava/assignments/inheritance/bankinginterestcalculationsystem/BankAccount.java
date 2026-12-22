package corejava.assignments.inheritance.bankinginterestcalculationsystem;

public class BankAccount {
	double interest;
	int rate;
	
	void setRate(int rate) {
		 this.rate = rate;
	}
	
	
	public void calculateInterest(double amount) {		
		interest=(amount*rate)/100;
	}

}
