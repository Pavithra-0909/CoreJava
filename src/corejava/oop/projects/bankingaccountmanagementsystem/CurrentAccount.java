package corejava.oop.projects.bankingaccountmanagementsystem;

public class CurrentAccount extends BankAccount{
      double overdraftLimit=100000;
      
      public CurrentAccount(String accountHolder,long accountNumber,double balance) {
	    	super(accountHolder, accountNumber,balance);
	   }
      
      @Override
	   public void calculateInterest(double amount){
	    	interest=(amount*rate)/100;  	 
	     }
      
      public double calculateAvailableWithdrawalLimit() {
    	  double maximum_withdrawal=balance+overdraftLimit;
    	  return maximum_withdrawal;
      }
	
	   @Override
	    public void displayDetails() {
			 super.displayDetails();
			 System.out.println("\nCurrent Account Details");
			 System.out.println("Maximum Withdrawal Amount: "+calculateAvailableWithdrawalLimit());	
			 System.out.printf("Current Account Interest: "+"Rs."+"%.2f",interest); 
		 }
}
