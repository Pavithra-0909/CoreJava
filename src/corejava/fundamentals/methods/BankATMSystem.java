package corejava.fundamentals.methods;
import java.util.Scanner;
public class BankATMSystem {
    static double balance=20000;
    	   double deposit;
    	   double withdraw;
    
    public static void checkBalance() {
    	System.out.println("Your Balance is: "+balance);
    }
    
    public void  deposit(double deposit) {
    balance=balance+deposit;
    System.out.println("Deposited Amount: "+deposit);
    checkBalance(); 
    }
    
    public void withdraw(double withdraw) {
    	if(withdraw<=balance) {
    		balance=balance-withdraw;
    		System.out.println("Withrawal Amount: "+withdraw);
        	checkBalance();
    	}else {
    		System.out.println("Insufficient Balance!");
    	}	
    }
    
    
   
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		BankATMSystem bank=new BankATMSystem();
		
		boolean transaction=true;
		while(transaction) {
			System.out.println("\n=====ATM MENU=====");
			System.out.println("1. Check Balance\n2. Deposit Money\n3. Withdraw\n4. Exit");
			System.out.print("Select an option: ");
			int choice=sc.nextInt();
			
			switch(choice) {
			case 1: 
				checkBalance();
				break;
			case 2:
				System.out.print("Enter Deposit Amount: ");
				double deposit=sc.nextDouble();
				bank.deposit(deposit);
				break;
			case 3:
				System.out.print("Enter Withdrawal Amount: ");
				double withdraw=sc.nextDouble();
				bank.withdraw(withdraw);
				break;
			case 4:
				System.out.println("Thank You for Visiting!");
				transaction=false;
				break;
			default:
				System.out.println("Invalid Option Selected...Please Select a vaild Option!");
					
			}
			
		}
	    sc.close();

	}

}
