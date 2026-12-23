package corejava.fundamentals.methods;
import java.util.Scanner;
import java.util.Random;

public class RockPaperScissorGame {

    static int computerScore;
    static int userScore;
    static int tie;

    static String[] game = {"Rock", "Paper", "Scissor"};

    static Scanner sc = new Scanner(System.in);
    static Random rm = new Random();

    public static void startGame() {

        System.out.println("**** ROCK PAPER SCISSOR GAME ****");
        System.out.println("Enter Your Choice (From 0 to 2): ");

        int userchoice = sc.nextInt();

        while (userchoice < 0 || userchoice > 2) {
            System.out.println("Invalid Choice! Please Enter Choice only from 0 to 2!");
            userchoice = sc.nextInt();
        }
        checkScore(userchoice);
    }

    public static void checkScore(int userchoice) {
        String userinput = game[userchoice];
        System.out.println("Your Choice: " + userinput);
        System.out.println();
        System.out.println("Computer is Choosing....");
        int computerchoice = rm.nextInt(3);
        String computerinput = game[computerchoice];
        System.out.println("Computer Choice: " + computerinput);
        
        if (userinput.equals(computerinput)) {

            System.out.println("TIE GAME!!!");

            tie++;
        }

        else if ((userinput.equals("Rock") && computerinput.equals("Scissor")) || (userinput.equals("Scissor") && computerinput.equals("Paper")) || (userinput.equals("Paper") && computerinput.equals("Rock"))) 
        {
            System.out.println("YOU WIN!!!");
            userScore++;
        }

        else {
            System.out.println("COMPUTER WIN!!!");
            computerScore++;
        }
    }

    public static void score() {
        System.out.println("Your Score: " + userScore);
        System.out.println("Computer Score: " + computerScore);
        System.out.println("Tie: " + tie);
    }

    public static void main(String[] args) {
        boolean start = true;
        while (start) {
            System.out.println("\n**** GAME MENU ****");
            System.out.println("1. Start Game");
            System.out.println("2. Check Score");
            System.out.println("3. Exit");
            
            System.out.println("Enter Choice: ");
            int choice = sc.nextInt();
            
            switch(choice) {

                case 1:
                    startGame();
                    break;

                case 2:
                    score();
                    break;

                case 3:
                    System.out.println("Game Exited!");
                    start = false;
                    break;

                default:
                    System.out.println("Invalid Choice! Please Enter a valid Choice!!");
            }
        }

        sc.close();
    }
}
