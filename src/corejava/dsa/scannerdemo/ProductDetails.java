package corejava.dsa.scannerdemo;
import java.util.Scanner;
public class ProductDetails {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("*****PRODUCT DETAILS******");
		System.out.println("Enter Product ID:");
		int productId=sc.nextInt();
		
		System.out.println("Enter Product Name:");
		String productname=sc.next();
		
		System.out.println("Enter Product Availability(true/false):");
		boolean productavailable=sc.nextBoolean();
		
		System.out.println("Enter Product Quantity:");
		int productquantity=sc.nextInt();
		

		System.out.println("Enter Product Price:");
		double productprice=sc.nextDouble();
		
		
		System.out.println("Enter Product Discount:");
		int productdiscount=sc.nextInt();
	   
	
			
		System.out.println("Enter Product Code:");
		long productcode=sc.nextInt();
		
		
		System.out.println("Enter Company Code(Single character):");
		char companycode=sc.next().charAt(0);
		
			
		
		if(productavailable) {
			String product_description="Here's Your Product Details";
			System.out.println(product_description);
			System.out.println("Product ID: "+productId);
			System.out.println("Product Name: "+productname);
			System.out.println("Product Quantity: "+productquantity);
			double amount=productprice*productquantity;
			System.out.println("Product Price: "+(amount));
			System.out.println("Product Discount: "+productdiscount); 
		    double final_price=(amount*productdiscount/100);
		    System.out.println("Final Product Price after discount:"+final_price);
		    System.out.println("Product Code: "+productcode);
			System.out.println("Company Code: "+companycode);
		
		}else {
			 System.out.println("Product Not Available!");
		}
		sc.close();

	}

}
