import java.util.Random;
import java.util.Scanner;
public class Game {
    public static void main(String[] args) {
        Random random=new Random();
        Scanner scanner = new Scanner(System.in);

        int guess;
        int attempts=0;
        int min=1;
        int max=100;

        int randomNumber=random.nextInt(min, max+1);
        //first is inclusive, second is exclusive, thats why +1

        System.out.println("Number guessing name!");
        System.out.printf("Guess the number between %d-%d\n", min, max);

        do{
            System.out.print("enter a guess: ");
            guess=scanner.nextInt();
            attempts++;
            if(guess<randomNumber){
                System.out.println("TOO LOW! TRY AGAIN");
            }
            else if(guess>randomNumber){
                System.out.println("TOO HIGH! TRY AGAIN");
            }
            else{
                System.out.println("Correct! The number is " + randomNumber);
                System.out.println("You took " +attempts+ " attempts");
            }
        }while(guess != randomNumber);
        scanner.close();
    }
}
