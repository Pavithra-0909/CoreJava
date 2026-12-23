package corejava.projects.atmsoftwaresystem;

public class AccountHolder extends User {

	private Account account;

	public AccountHolder(Account account) {
		this.account=account;
	}

	@Override
	public void showMenu() {
		System.out.println("\n===== ACCOUNT HOLDER MENU =====");
		System.out.println("1.Withdraw Money");
		System.out.println("2.Deposit Money");
		System.out.println("3.Check Balance");
		System.out.println("4.Logout");
	}

	public void withdraw(double amount) {

		if(amount<=0) {
			System.out.println("Invalid Amount!");
		}
		else if(amount%100!=0) {
			System.out.println("Amount Must Be In Multiples Of 100!");
		}
		else if(account.getBalance()>=amount) {
			account.setBalance(account.getBalance()-amount);
			System.out.println("Withdrawal Successful!");
			System.out.println("Remaining Balance: Rs."+account.getBalance());
		}
		else {
			System.out.println("Insufficient Balance!");
		}
	}

	public void deposit(double amount) {

		if(amount<=0) {
			System.out.println("Invalid Amount!");
		}
		else if(amount%100!=0) {
			System.out.println("Amount Must Be In Multiples Of 100!");
		}
		else {
			account.setBalance(account.getBalance()+amount);
			System.out.println("Deposit Successful!");
			System.out.println("Updated Balance: Rs."+account.getBalance());
		}
	}

	public void checkBalance() {
		System.out.println("Available Balance: Rs."+account.getBalance());
	}
}
