package corejava.oop.encapsulation;

public class BankTransactions {
  private double balance;
  
  public void withdraw(double withdraw) {
	  if(balance>=withdraw) {
		  balance=balance-withdraw;
		  System.out.println("Withdraw Successful");
	  }else {
		  System.out.println("Insufficient Balance!!!");  
	 }
  }
}
