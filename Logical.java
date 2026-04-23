import java.util.Scanner;
public class Logical{
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        // && = AND (all conditions must be true)
        // || = OR (any one condition should be true)
        // ! = NOT (not true )

        // int temp;
        // System.out.print("enter the temperature: ");
        // temp=scanner.nextInt();
        // if(temp<=30 && temp>=0){
        //     System.out.print("weather is good");
        // }
        // else if(temp>30 || temp<0){
        //     System.out.println("weather is bad");
        // }
 
        String username;
        //username must be between 4-12 characters
        //username must contain spaces or underscores

        System.out.print("Enter the username: ");
        username=scanner.nextLine();
        if(username.length()<4 || username.length()>12){
            System.out.println("username must be between 4-12 characters!");
        }
        else if(username.contains(" ") || username.contains("_")){
            System.out.println("Username must not contain spaces or underscores!");
        }
        else{
            System.out.println("welcome " + username);
        }

        scanner.close();
    }
}