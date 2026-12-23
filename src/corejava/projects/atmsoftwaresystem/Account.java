package corejava.projects.atmsoftwaresystem;

public class Account {

	private String username;
	private String location;
	private String accountNumber;
	private String pin;
	private double balance;

	public Account(String username,String location,String accountNumber,String pin,double balance) {
		this.username=username;
		this.location=location;
		this.accountNumber=accountNumber;
		this.pin=pin;
		this.balance=balance;
	}

	public String getUsername() {
		return username;
	}

	public String getLocation() {
		return location;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public String getPin() {
		return pin;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance=balance;
	}

	public void displayAccount() {
		System.out.println("Username: "+username);
		System.out.println("Location: "+location);
		System.out.println("Account Number: "+accountNumber);
		System.out.println("Balance: Rs."+balance);
	}
}
