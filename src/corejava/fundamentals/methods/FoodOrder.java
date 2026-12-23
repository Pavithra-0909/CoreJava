package corejava.fundamentals.methods;
import java.util.Scanner;
public class FoodOrder {
	int orderId;
	String customerName;
	String restaurantName;
	String foodItem;
	int quantity;
	double price;
	double bill;
	double discount;
	double deliveryCharge;
	double totalBill;

	public FoodOrder(int orderId, String customerName, String restaurantName, String foodItem, int quantity, double price) {
		this.orderId = orderId;
		this.customerName = customerName;
		this.restaurantName = restaurantName;
		this.foodItem = foodItem;
		this.quantity = quantity;
		this.price = price;
	}

	public double calculateBill() {
		bill = quantity * price;
		return bill;
	}

	public double calculateDiscount() {
		if(bill>1000) {
			discount = (bill*15)/100;
		}
		else {
			discount = 0;
		}
		return discount;
	}

	public double deliveryCharge() {
		if(bill<500) {
			deliveryCharge=50;
		}
		else {
			deliveryCharge=0;
		}
		return deliveryCharge;
	}

	public void printBill() {
		calculateBill();
		calculateDiscount();
		deliveryCharge();
		totalBill = bill - discount + deliveryCharge;

		System.out.println("\n------- Customer Bill -------");
		System.out.println("Order ID: " + orderId);
		System.out.println("Customer Name: " + customerName);
		System.out.println("Restaurant Name: " + restaurantName);
		System.out.println("Food Item: " + foodItem);
		System.out.println("Quantity: " + quantity);
		System.out.println("Price per Item: " + price);
		System.out.println("Total Bill: " + bill);
		System.out.println("Discount: " + discount);
		System.out.println("Delivery Charge: " + deliveryCharge);
		System.out.println("Final Bill: " + totalBill);
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Customer 1 Details:");
		System.out.print("Enter Order ID: ");
		int orderId1 = sc.nextInt();
		sc.nextLine();

		System.out.print("Enter Customer Name: ");
		String customerName1 = sc.nextLine();

		System.out.print("Enter Restaurant Name: ");
		String restaurantName1 = sc.nextLine();

		System.out.print("Enter Food Item: ");
		String foodItem1 = sc.nextLine();

		System.out.print("Enter Quantity: ");
		int quantity1 = sc.nextInt();

		System.out.print("Enter Price: ");
		double price1 = sc.nextDouble();

		FoodOrder fo1 = new FoodOrder(orderId1, customerName1, restaurantName1, foodItem1, quantity1, price1);

		System.out.println("Enter Customer 2 Details:");
		System.out.print("Enter Order ID: ");
		int orderId2 = sc.nextInt();
		sc.nextLine();

		System.out.print("Enter Customer Name: ");
		String customerName2 = sc.nextLine();

		System.out.print("Enter Restaurant Name: ");
		String restaurantName2 = sc.nextLine();

		System.out.print("Enter Food Item: ");
		String foodItem2 = sc.nextLine();

		System.out.print("Enter Quantity: ");
		int quantity2 = sc.nextInt();

		System.out.print("Enter Price: ");
		double price2 = sc.nextDouble();

		FoodOrder fo2 = new FoodOrder(orderId2, customerName2, restaurantName2, foodItem2, quantity2, price2);

		System.out.println("Enter Customer 3 Details:");
		System.out.print("Enter Order ID: ");
		int orderId3 = sc.nextInt();
		sc.nextLine();

		System.out.print("Enter Customer Name: ");
		String customerName3 = sc.nextLine();

		System.out.print("Enter Restaurant Name: ");
		String restaurantName3 = sc.nextLine();

		System.out.print("Enter Food Item: ");
		String foodItem3 = sc.nextLine();

		System.out.print("Enter Quantity: ");
		int quantity3 = sc.nextInt();

		System.out.print("Enter Price: ");
		double price3 = sc.nextDouble();

		FoodOrder fo3 = new FoodOrder(orderId3, customerName3, restaurantName3, foodItem3, quantity3, price3);

		System.out.println("------- Customer 1 Bill -------");
		fo1.printBill();

		System.out.println("\n------- Customer 2 Bill -------");
		fo2.printBill();

		System.out.println("------- Customer 3 Bill -------");
		fo3.printBill();

		sc.close();
	}
}
