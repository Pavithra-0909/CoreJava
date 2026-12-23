package corejava.projects.atmsoftwaresystem;

public class ATMSystem {

	private Account[] accounts=new Account[100];
	private int count=0;

	public void addAccount(Account account) {

		if(count<accounts.length) {
			accounts[count]=account;
			count++;
			System.out.println("Account Created Successfully!");
		}
		else {
			System.out.println("Account Limit Reached!");
		}
	}

	public boolean checkAccount(String accountNumber) {

		for(int i=0;i<count;i++) {
			if(accounts[i].getAccountNumber().equals(accountNumber)) {
				return true;
			}
		}

		return false;
	}

	public Account authenticateUser(String accountNumber,String pin) {

		for(int i=0;i<count;i++) {
			if(accounts[i].getAccountNumber().equals(accountNumber)&&accounts[i].getPin().equals(pin)) {
				return accounts[i];
			}
		}

		return null;
	}

	public void viewAllAccounts() {

		if(count==0) {
			System.out.println("No Accounts Available!");
			return;
		}

		for(int i=0;i<count;i++) {
			System.out.println("\n===== Account "+(i+1)+" =====");
			accounts[i].displayAccount();
		}
	}

	public void deleteAccount(String accountNumber) {

		for(int i=0;i<count;i++) {

			if(accounts[i].getAccountNumber().equals(accountNumber)) {

				for(int j=i;j<count-1;j++) {
					accounts[j]=accounts[j+1];
				}

				accounts[count-1]=null;
				count--;

				System.out.println("Account Deleted Successfully!");
				return;
			}
		}

		System.out.println("Account Not Found!");
	}
}
