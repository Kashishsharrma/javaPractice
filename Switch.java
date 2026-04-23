import java.util.Scanner;
public class Switch {
    public static void main(String[] args) {
    //enhanced switch=a replacement to many else if statements
        Scanner scanner=new Scanner(System.in);
        String day;
        System.out.print("Enter the day of the week: ");
        day=scanner.next();

        switch(day){
            case "Monday", "Tuesday", "Wednesday", "Thursday", "Friday"-> System.out.println("Weekday");
            case "Saturday", "Sunday"-> System.out.println("Weekend");
        }
        scanner.close();

    }
}

//break= break out of a loop
// continue = skip current iteration of a loop(skip)