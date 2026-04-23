import java.util.Scanner;
import java.util.Random;
public class slotMachine {
    public static void main(String[] args) {

        Scanner scanner =new Scanner(System.in);

        //declare variables
        int balance=100;
        int bet;
        int payout;
        String [] row;
        String playAgain;

        //display welcome message
        System.out.println("Welcome to Slot machine");
        System.out.println("Symbols: $ # @ * & ");

        //play if balance > 0
        while(balance>0){
            //enter bet amount
        System.out.println("Current Balance: " +balance);
        System.out.print("Place your bet amount: ");
        bet=scanner.nextInt();
        scanner.nextLine();
            //verify if the bet > balance
        if(bet>balance){
            System.out.println("Insufficient funds!");
            continue; //to go back to starting
        }
        else if(bet<=0){
            System.out.println("Bet must be greater than 0!");
        }
            // subtract bet from balance
        else{
            balance -=bet;
        }
        //spin row
        System.out.println("Spinning...");
        row=spinRow();
        printRow(row);
        payout=getPayout(row, bet);
        if(payout>0){
            System.out.println("you won $"+ payout);
            balance+=payout;
        }else{
            System.out.println("Sorry! you lost this round!");
        }
        System.out.print("Do you want to play again? (y/n): ");
        playAgain=scanner.nextLine().toUpperCase();

        if(!playAgain.equals("Y")){
            break;
        }
    }

        scanner.close();
    }
    static String[] spinRow(){
        String[] symbols={ "$", "#", "@", "*", "&"};
        String[] row=new String[3];
        Random random = new Random();

        for(int i=0; i<3; i++){
            row[i]=symbols[random.nextInt(symbols.length)];
        }

        System.out.println(row[0]+row[1]+row[2]);
        return row;
    }
    static void printRow(String[] row){
        System.out.println(" "+ String.join(" | ", row));
    }
    static int getPayout(String[] row, int bet){
        if(row[0].equals(row[1]) && row[1].equals(row[2])){
            return switch(row[0]){
                case "$" -> bet*3;
                case "#" -> bet*4;
                case "*" -> bet*5;
                case "@" -> bet*10;
                case "&" -> bet*3;
                default -> 0;
            };
        }
        return 0;
    }
}
