package corejava.fundamentals.controlstatements.ifstatements;
import java.util.Scanner;
public class OnlineShoppingDiscount {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Purchase Amount:");
		double purchase_amount=sc.nextDouble();
		System.out.print("Is the customer a Premium Member? (true/false):");
	    boolean premium=sc.nextBoolean();
	    
	    if(premium==true) {
	    	if(purchase_amount>10000) {
	    	double premium_discount=(purchase_amount*20)/100;
	    	double final_amount=purchase_amount-premium_discount;
	    	System.out.println("Purchase amount with discount applied= ₹"+final_amount);
	        }else{
	        	if(purchase_amount>5000 && purchase_amount<=10000) {
	        		double premium_discount=(purchase_amount*10)/100;
	    	    	double final_amount=purchase_amount-premium_discount;
	    	    	System.out.println("Purchase amount with discount applied= ₹"+final_amount);
	        	}else {
	        		System.out.println("Discount is Applied for purchases above ₹5000 & ₹10000\nPurchase amount=₹"+purchase_amount);
	             }
	        	}
	    	}else {
	    		if(purchase_amount>10000) {
	    		double discount=(purchase_amount*10)/100;
		    	double final_amount=purchase_amount-discount;
		    	System.out.println("Purchase amount with discount applied= ₹"+final_amount);
	    	    }else {
	    	    	if(purchase_amount>5000 && purchase_amount<=10000) {
	    	    		double discount=(purchase_amount*5)/100;
	    		    	double final_amount=purchase_amount-discount;
	    		    	System.out.println("Purchase amount with discount applied= ₹"+final_amount);
	    	    	    }else {
	    	    	    	System.out.println("Discount is Applied for purchases above ₹5000 & ₹10000\nPurchase amount=₹"+purchase_amount);
	    	    	    }
	    	    }		
	    	}
sc.close();
	}

}
