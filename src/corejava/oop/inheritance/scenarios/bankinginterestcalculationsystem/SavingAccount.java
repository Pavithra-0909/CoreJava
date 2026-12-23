package corejava.oop.inheritance.scenarios.bankinginterestcalculationsystem;

public class SavingAccount extends BankAccount {
	
	@Override
	public void calculateInterest(double amount) {		
		interest=(amount*rate)/100;
		System.out.printf("\nSavings Account Interest: "+"Rs."+"%.2f",interest);	
	}
}
