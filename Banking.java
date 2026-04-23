import java.util.Scanner;
public class Banking {
    static Scanner scanner=new Scanner(System.in);
    public static void main(String[] args) {

        //declare variables
        double balance=100;
        boolean isRunning=true;
        int choice;

        while(isRunning){
        //display menu
        System.out.println("Choose what process you want to perform");
        System.out.println("1. Show Balance");
        System.out.println("2. Deposit an amount");
        System.out.println("3. Withdraw an amount");
        System.out.println("4. EXIT");

        //get and process users choice
        System.out.print("Enter your choice(1-4):");
        choice=scanner.nextInt();

        switch(choice){
            case 1->showBalance(balance);
            case 2->{ balance += deposit(); showBalance(balance);}
            case 3->{ balance -= withdraw(balance); showBalance(balance); }
            case 4-> isRunning=false;

            default -> System.out.println("INVALID CHOICE!");
        }}


        //Exit message
        System.out.println("thanks for coming!");
        scanner.close();
    }
    //showBalance()
    static void showBalance(double balance){
        System.out.printf("$%.2f\n", balance);
    }
     //deposit()
     static double deposit(){
        double depositAmount;
        System.out.print("how much money you want to deposit?");
        depositAmount=scanner.nextDouble();
        if(depositAmount<0){
            System.out.println("Amount cant be negative");
            return 0;
        }
        else{
            System.out.println(depositAmount);
            return depositAmount;
        }
    }
    static double withdraw(double balance){
        double withdrawal;
        System.out.print("how much amount you want to withdraw?");
        withdrawal=scanner.nextDouble();
        if(withdrawal>balance){
            System.out.println("you dont have enough balance");
            return 0;
        }
        else{
            System.out.println(withdrawal);
            return withdrawal;
        }
    }
}
