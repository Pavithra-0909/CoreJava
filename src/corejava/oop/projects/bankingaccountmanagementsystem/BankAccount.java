package corejava.oop.projects.bankingaccountmanagementsystem;

public class BankAccount {
     long accountNumber;
     String accountHolder;
     double balance,interest;
     int rate;
      
     public BankAccount(String accountHolder,long accountNumber,double balance) {
    	 this.accountHolder=accountHolder;
    	 this.accountNumber=accountNumber;
    	 this.balance=balance;
     }
     
     public void setRate(int rate) {
		this.rate = rate;
	}

	 public void calculateInterest(double amount){
    	interest=(amount*rate)/100;  	 
     }
	 
	 public void displayDetails() {
		 System.out.println("Account Holder Name: "+accountHolder);
		 System.out.println("Account Number: "+accountNumber);
		 System.out.println("Balance: "+balance);	 
	 }
}
