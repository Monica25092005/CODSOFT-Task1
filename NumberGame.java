import java.util.Random;
import java.util.Scanner;

public class NumberGame {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Random random=new Random();

        int score=0;
        boolean playAgain=true;

        System.out.println("Welcome to the Number Guessing Game!");

        while(playAgain){
            int number=random.nextInt(100)+1;
            int attempts=0;
            int maxAttempts=5;
            boolean guessedCorrectly=false;

            System.out.println("\nI have selected a number between 1 and 100.");
            System.out.println("You have "+maxAttempts +" attemps. Good luck!");
       
            while(attempts<maxAttempts){
                System.out.println("Enter your guess");
                int guess =sc.nextInt();
                attempts++;

                if(guess==number){
                    System.out.println("Correct! You guessed the number in "+attempts+" attempts.");
                    guessedCorrectly=true;
                    score++;
                    break;
                }
                else if(guess<number){
                    System.out.println("Too high");
                }
                else{
                     System.out.println("Too low");
                }
            }
             
            if(!guessedCorrectly){
                 System.out.println("You lost! The correct number was:"+number);
            }
            System.out.println("Your current score: "+score);
        
             System.out.println("nDo you want to play again?(yes/no): ");
             String choice=sc.next();

             if(!choice.equalsIgnoreCase("yes")){
                playAgain=false;
             }
        }
        System.out.println("\nThanks for playing! Final Score: "+ score);
        sc.close();
    }
}
