package corejava.oop.projects.bankingaccountmanagementsystem;
import java.util.Scanner;

public class BankAccountMain {

    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        BankAccount[] accounts=new BankAccount[3];

        String[] accountNames={"Savings Account","Current Account","Fixed Deposit Account"};

        System.out.print("Enter Account Holder Name: ");
        String name=sc.nextLine();

        System.out.print("Enter Account Number: ");
        long accountNumber=sc.nextLong();

        System.out.print("Enter Account Balance: ");
        double balance=sc.nextDouble();

        for (int i=0;i<accounts.length;i++) {

            System.out.println("\n===== "+accountNames[i]+" =====");

            if(i==0) {
                accounts[i]=new SavingsAccount(name, accountNumber, balance);
            } 
            else if (i==1) {
                accounts[i]=new CurrentAccount(name, accountNumber, balance);
            } 
            else {
                System.out.print("Enter Deposit Duration (Years): ");
                int duration=sc.nextInt();
                accounts[i]=new FixedDepositAccount(name, accountNumber, balance, duration);
            }

            System.out.print("Enter Interest Rate: ");
            int rate=sc.nextInt();

            accounts[i].setRate(rate);
        }

        System.out.print("\nEnter Amount for Interest Calculation: ");
        double amount=sc.nextDouble();

        for (int i=0;i<accounts.length;i++) {
            accounts[i].calculateInterest(amount);
        }

        for (int i=0;i<accounts.length;i++) {
            System.out.println("\n========== "+accountNames[i]+" ==========");
            accounts[i].displayDetails();
        }

        sc.close();
    }
}
