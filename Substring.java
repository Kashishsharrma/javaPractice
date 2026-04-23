import java.util.Scanner;
public class Substring {
    public static void main(String[] args) {
         // .substring()=a method used to extract a portion of a string,
         // .substring(start,end )
        Scanner scanner =new Scanner(System.in);
        String email;
        String username;
        String domain;

        System.out.print("Enter your email: ");
        email=scanner.nextLine();

        if(email.contains ("@")){
            username=email.substring(0, email.indexOf("@"));
            System.out.println("username: "+username);
            domain=email.substring(email.indexOf("@")+1);
            System.out.println("domain: "+domain);
        }
        else{
            System.out.println("Invalid email!");
        }
        scanner.close();

    }
    
}
