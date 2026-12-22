package corejava.assignments.classandobject;

public class Mobile {
    static String brand="Samsung";
    String model;
    int price;
    String color;
    
    
    
    static {
    	System.out.println("Mobile Store Opened\n");
    }
    
    {
    	System.out.println("Mobile Object Created");
    }
	
	public static void main(String[] args) {
		Mobile m1=new Mobile();
		Mobile m2=new Mobile();
		
		m1.model="Galaxy A55";
		m1.price=35000;
		m1.color="Black";
		
		m2.model="Galaxy S24";
		m2.price=75000;
		m2.color="Blue";
		
		 System.out.println();
	    System.out.println("Brand : "+brand);
		System.out.println("\nMobile1");
		System.out.println("\nModel : "+m1.model+"\nPrice : "+m1.price+"\nColor : "+m1.color);
		System.out.println("\nMobile2");
		System.out.println("\nModel : "+m2.model+"\nPrice : "+m2.price+"\nColor : "+m2.color);
	
	}

}
