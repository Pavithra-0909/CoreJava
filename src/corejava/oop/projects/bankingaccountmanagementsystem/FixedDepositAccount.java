package corejava.oop.projects.bankingaccountmanagementsystem;

public class FixedDepositAccount extends BankAccount{
    int depositDuration;
	public FixedDepositAccount(String accountHolder,long accountNumber,double balance,int depositDuration) {
    	super(accountHolder, accountNumber,balance);
    	this.depositDuration = depositDuration;
    }
	
	 @Override
	   public void calculateInterest(double amount){
	    	interest=(amount*rate*depositDuration)/100;  	 
	   }
	 
	 @Override
	    public void displayDetails() {
			 super.displayDetails();
			 System.out.println("\nFixed Deposit Account Details");
			 System.out.println("Deposit Duration: "+depositDuration+" years");
			 System.out.printf("Fixed Deposit Account Interest: "+"Rs."+"%.2f",interest); 
		 }
	
	
}
