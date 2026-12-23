package corejava.oop.projects.bankingaccountmanagementsystem;

public class SavingsAccount extends BankAccount{
       double minimumBalance=50;
       
       public SavingsAccount(String accountHolder,long accountNumber,double balance) {
	    	super(accountHolder, accountNumber,balance);
	   }
	   
     
	   public void checkMinimumBalance() 
	   {
		   if (balance>=minimumBalance) {
		        System.out.println("Minimum balance maintained.");
		    }else {
		        System.out.println("Maintain minimum balance of Rs.50.0!");
		    }
	   }
	   
	  
	   @Override
	   public void calculateInterest(double amount){
	    	interest=(amount*rate)/100;  	 
	     }
	
	   @Override
	    public void displayDetails() {
			 super.displayDetails();
			 System.out.println("\nSavings Account Details");
			 System.out.println("Minimum Balance: "+minimumBalance);
			 System.out.printf("Savings Account Interest: "+"Rs."+"%.2f",interest); 
		 }
}
