package corejava.fundamentals.operators.logicaloperators;
import java.util.Scanner;
public class MaximumOfThree {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter First number: ");
        int number1 = sc.nextInt();

        System.out.print("Enter Second number: ");
        int number2 = sc.nextInt();
        
        System.out.print("Enter Third number: ");
        int number3= sc.nextInt();
        
        String result = number1 >= number2 && number1>=number3 ? "First Nmmber is Largest" : number2 >= number1 && number2>=number3 ? "Second Number is Largest":"Third Number is Largest";
        System.out.println("Result: " + result);
        sc.close();
	}

}
