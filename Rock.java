import java.util.Scanner;
import java.util.Random;

public class Rock {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        Random random=new Random();

        //declare variables
        String[] choices={"rock", "paper", "scissors"};
        String userChoice;
        String computerChoice;
        String playAgain="yes";

        //get a choice from the user
        do{
        System.out.print("Enter your move(rock, paper, scissors); ");
        userChoice=scanner.nextLine().toLowerCase();

        if(!userChoice.equals("rock") 
            && !userChoice.equals("paper") 
            && !userChoice.equals("scissors")){
            System.out.println("Invalid Choice!");
            continue;
        }
        //get a random choice from computer
        computerChoice=choices[random.nextInt(3)];
        System.out.println("Player 2's move: "+computerChoice);

        //check win conditons
        if(userChoice==computerChoice){
            System.out.println("It's a tie!");
        }
        else if(userChoice.equals("rock") && computerChoice.equals("scissors")
                || userChoice.equals("scissors") && computerChoice.equals("paper")
                || userChoice.equals("paper") && computerChoice.equals("rock")){
            System.out.println("You win!");
        }
        else{
            System.out.println("You lose");
        }
        System.out.print("Do you want to play again?: ");
        playAgain=scanner.nextLine().toLowerCase();

        //ask to play again

        //bye message
        }while(playAgain.equals("yes"));

        System.out.println("Thanks for playing!");
        scanner.close();
    }
}
