package corejava.oop.inheritance.scenarios.bankinginterestcalculationsystem;

public class FixedDepositAccount extends BankAccount{
    
	@Override
	public void calculateInterest(double amount) {	
		interest=amount*rate/100;
		System.out.printf("\nFixed Deposit Interest: "+"Rs."+"%.2f",interest);
	}
}
