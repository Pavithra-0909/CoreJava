package corejava.fundamentals.operators.logicaloperators;
import java.util.Scanner;
public class WeekendCheck {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        int day = sc.nextInt();

        String result = day == 6 || day == 7 ? "Weekend" : "Weekday";

        System.out.println(result);
        sc.close();
	}

}
