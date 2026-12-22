package corejava.arrays;
import java.util.Scanner;
import java.util.Random;

public class RockPaperScissorGame {

	public static void main(String[] args) {
		String[] game= {"Rock","Paper","Scissor"};
		Scanner sc=new Scanner(System.in);
		
		System.out.println("****ROCK PAPER SCISSOR GAME****");
		
		System.out.println("Enter Your Choice(From 0 to 2): ");
		int userchoice=sc.nextInt();
		
		while(userchoice<0 && userchoice>3) {
			System.out.println("Invalid Choice! Please Enter Choice only from 0 to 2! ");
			userchoice=sc.nextInt();
		}
		
		String userinput=game[userchoice];
		System.out.println("Your Choice: "+userinput);
		
		Random rm=new Random();
		System.out.println();
		System.out.println("Computer is Choosing....");
		int computerchoice=rm.nextInt(3);
		String computerinput=game[computerchoice];
		System.out.println("Computer Choice: "+computerinput);
		
		if(userinput.equals("Rock") && computerinput.equals("Scissor") || userinput.equals("Scissor") && computerinput.equals("Paper") || userinput.equals("Paper") && computerinput.equals("Rock")) 
		{
			System.out.println("YOU WIN!!!");
		}
		else if(userinput.equals(computerinput)) {
			System.out.println("YOU WIN!!!");
		}
		else {
			System.out.println("COMPUTER WIN!!!");
		}
		
	   sc.close();	
	}

}
