package corejava.fundamentals.controlstatements;
import java.util.Scanner;
public class CharacterTYpe {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter an Alphabet: ");
        char alphabet=sc.next().charAt(0);
        
        String result= alphabet >= 'A' && alphabet <= 'Z'?"Uppercase":"Not Uppercase";
        System.out.println("Result: " + result);
	}

}
