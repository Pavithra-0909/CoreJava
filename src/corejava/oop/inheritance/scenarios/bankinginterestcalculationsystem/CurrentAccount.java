package corejava.oop.inheritance.scenarios.bankinginterestcalculationsystem;

public class CurrentAccount extends BankAccount{

	@Override
	public void calculateInterest(double amount) {
		interest=amount*rate/100;
		System.out.printf("\nCurrent Account Interest: "+"Rs."+"%.2f",interest);

	}
}
