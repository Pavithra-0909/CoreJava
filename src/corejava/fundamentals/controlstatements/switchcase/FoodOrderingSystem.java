package corejava.fundamentals.controlstatements.switchcase;
import java.util.Scanner;

public class FoodOrderingSystem {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("******FOOD MENU*****");
		System.out.println("1. Pizza\n2. Burger\n3. Sandwich\n4. Biryani\n5. Coffee");
		System.out.print("Select any food item number from the menu: ");
		int food_item=sc.nextInt();
		
		switch(food_item) {
		case 1:
			double pizza_price=250;
			System.out.println("Your Item: Pizza");
			System.out.println("Prize: ₹"+pizza_price);
		    break;
		case 2:
			double burger_price=300;
			System.out.println("Your Item: Burger");
			System.out.println("Prize: ₹"+burger_price);
		    break;
		case 3:
			double sandwich_price=350;
			System.out.println("Your Item: Sandwich");
			System.out.println("Prize: ₹"+sandwich_price);
		    break;
		case 4:
			double biryani_price=400;
			System.out.println("Your Item: Biryani");
			System.out.println("Prize: ₹"+biryani_price);
		    break;
		case 5:
			double coffee_price=450;
			System.out.println("Your Item: Coffee");
			System.out.println("Prize: ₹"+coffee_price);
		    break;
		}		
		sc.close();
	}

}
