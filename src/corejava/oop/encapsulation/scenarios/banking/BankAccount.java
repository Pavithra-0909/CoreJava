package corejava.oop.encapsulation.scenarios.banking;

public abstract class BankAccount {
	int accountNumber;
	String customerName;
	double balance;
	static int totalAccounts;
	
	public BankAccount(int accountNumber,String customerName,double balance,int totalAccounts) {
		this.accountNumber=accountNumber;
		this.customerName=customerName;
		this.balance=balance;
		BankAccount.totalAccounts=totalAccounts;
		
		totalAccounts++;
	}

	
}
