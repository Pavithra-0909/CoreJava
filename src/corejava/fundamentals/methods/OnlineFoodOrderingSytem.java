package corejava.fundamentals.methods;
import java.util.Scanner;
public class OnlineFoodOrderingSytem {
    static String[] foodItems= {
    		"Paneer Butter Masala with Roti", 
    		"Chicken Biryani", 
    		"Pav Bhaji", 
    		"Pani Puri", 
    		"Vanilla Ice Cream"
    		};
    double bill;
	double discount;
	double totalBill;
    int quantity;
    static double[] price= {250,300,200,20,40};
    
    public void displayMenu(String[] foodItems2,double[] price2) {
    	System.out.println("=========Food Menu=========\n");
    	System.out.println("Food Item --- Price\n");
    	for(int i=0;i<foodItems.length;i++) {
    		 System.out.println((i+1)+"."+foodItems[i]+" ----------  "+price[i]);
    		 System.out.println();
    		}
    }
    
    public double calculateBill(int quantity, double price) {
    	bill=quantity*price;
    	return bill;
    }
    
    public void calculateDiscount(double bill) {
    	if(bill>1000) {
    		discount=bill*10/100;
    	}else {
    		discount=0;
    	}
    }
    
    public void printBill() {
    	totalBill=bill-discount;
    	System.out.println("\n=====Your Food Bill=====");
    	if(bill>1000) {
        System.out.println("Total Bill: " + bill);
        System.out.println("Discount: " + discount);
        System.out.println("Final Bill: " + totalBill);
        }else {
        	System.out.println("Total Bill: " + bill);
        }
    }
    
    
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		OnlineFoodOrderingSytem ofs=new OnlineFoodOrderingSytem();
        ofs.displayMenu(foodItems,price);
        
        System.out.print("Select an Item: ");
        int choice=sc.nextInt();
        
        if(choice>=1 && choice<=5) {
            System.out.print("\nEnter quantity: ");
            int quantity=sc.nextInt();
            
        	ofs.calculateBill(quantity,price[choice-1]);
        	ofs.calculateDiscount(ofs.bill);
        	ofs.printBill();
        }else {
        	System.out.println("Invalid Choice!");
        }
        
        sc.close();  
	}
}
