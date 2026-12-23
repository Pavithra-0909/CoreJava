package corejava.oop.encapsulation;
import java.util.Scanner;
public class Cars {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Car car =new Car();
		System.out.println("Enter car model:");
        String model = sc.nextLine();
        
        System.out.println("Enter manufacturing year:");
        int year = sc.nextInt();
        
        car.setmodel(model);
        System.out.println("Model: "+car.getmodel());
        
        car.setyear(year);
        System.out.println("Year: "+car.getyear()); 
        
        sc.close();
	}

}
