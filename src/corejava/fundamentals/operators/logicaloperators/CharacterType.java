package corejava.fundamentals.operators.logicaloperators;
import java.util.Scanner;
public class CharacterType {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Character: ");
		char ch=sc.next().charAt(0);
		String result = (ch>='A' && ch<='Z')?"Uppercase":"Not Uppercase";
		System.out.println(result);
		sc.close();
	}

}
