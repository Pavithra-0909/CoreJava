package corejava.fundamentals.operators.logicaloperators;
import java.util.Scanner;
public class VoteEligibility {
      public static void main(String args[]) {
    	  Scanner sc=new Scanner(System.in);
    	  System.out.print("Enter age: ");
    	  int age=sc.nextInt();      
          String result = (age>=18 && age>0)?"Eligible to vote":"Not Eligible to vote";
          System.out.println(result); 
          sc.close();
      }
}
