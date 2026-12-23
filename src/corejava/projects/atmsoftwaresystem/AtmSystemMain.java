package corejava.projects.atmsoftwaresystem;
import java.util.Scanner;

public class AtmSystemMain {
    public static void main(String[] args) {

    		Scanner sc=new Scanner(System.in);

    		ATMSystem atm=new ATMSystem();

    		int choice;

    		do {

    			System.out.println("\n========== ATM SOFTWARE SYSTEM ==========");
    			System.out.println("1.Create Account");
    			System.out.println("2.Admin Login");
    			System.out.println("3.Account Holder Login");
    			System.out.println("4.Exit");

    			System.out.print("Enter Choice: ");
    			choice=sc.nextInt();

    			switch(choice) {

    			case 1:

    				System.out.print("Enter Username: ");
    				String username=sc.next();

    				System.out.print("Enter Location: ");
    				String location=sc.next();

    				System.out.print("Enter Account Number: ");
    				String accountNumber=sc.next();

    				if(atm.checkAccount(accountNumber)) {
    					System.out.println("Account Already Exists!");
    					break;
    				}

    				System.out.print("Create PIN: ");
    				String pin=sc.next();

    				System.out.print("Enter Initial Balance: ");
    				double balance=sc.nextDouble();

    				if(balance<0) {
    					System.out.println("Invalid Balance!");
    					break;
    				}

    				Account account=new Account(username,location,accountNumber,pin,balance);

    				atm.addAccount(account);

    				break;

    			case 2:
 
    				Admin admin=new Admin();

    				System.out.print("Enter Admin PIN: ");
    				String adminPin=sc.next();

    				if(admin.login(adminPin)) {

    					System.out.println("Admin Login Successful!");

    					User user=admin;

    					int adminChoice;

    					do {

    						user.showMenu();

    						System.out.print("Enter Choice: ");
    						adminChoice=sc.nextInt();

    						switch(adminChoice) {

    						case 1:
    							atm.viewAllAccounts();
    							break;

    						case 2:
    							System.out.print("Enter Account Number: ");
    							String deleteNumber=sc.next();
    							atm.deleteAccount(deleteNumber);
    							break;

    						case 3:
    							System.out.println("Admin Logged Out!");
    							break;

    						default:
    							System.out.println("Invalid Choice!");
    						}

    					}while(adminChoice!=3);

    				}
    				else {
    					System.out.println("Invalid Admin PIN!");
    				}

    				break;

    			case 3:

    				System.out.print("Enter Account Number: ");
    				String loginNumber=sc.next();

    				System.out.print("Enter PIN: ");
    				String loginPin=sc.next();

    				Account loggedAccount=atm.authenticateUser(loginNumber,loginPin);

    				if(loggedAccount!=null) {

    					System.out.println("Login Successful!");

    					AccountHolder holder=new AccountHolder(loggedAccount);

    					User user1=holder;

    					int userChoice;

    					do {

    						user1.showMenu();

    						System.out.print("Enter Choice: ");
    						userChoice=sc.nextInt();

    						switch(userChoice) {

    						case 1:
    							System.out.print("Enter Withdrawal Amount: ");
    							double withdrawAmount=sc.nextDouble();
    							holder.withdraw(withdrawAmount);
    							break;

    						case 2:
    							System.out.print("Enter Deposit Amount: ");
    							double depositAmount=sc.nextDouble();
    							holder.deposit(depositAmount);
    							break;

    						case 3:
    							holder.checkBalance();
    							break;

    						case 4:
    							System.out.println("Logged Out Successfully!");
    							break;

    						default:
    							System.out.println("Invalid Choice!");
    						}

    					}while(userChoice!=4);

    				}
    				else {
    					System.out.println("Invalid Account Number or PIN!");
    				}

    				break;

    			case 4:
    				System.out.println("Thank You For Using ATM!");
    				break;

    			default:
    				System.out.println("Invalid Choice!");
    			}

    		}while(choice!=4);

    		sc.close();
	}
}