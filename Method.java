import java.util.Scanner;
public class Method {
    public static void main(String[] args) {
        // method=a block of reusable code that is executed when its called 
        // methods are unfamiliar with the variables declared within other methods
         Scanner scanner=new Scanner(System.in);
    
        String name;
        int age;

        System.out.print("Enter your name: ");
        name=scanner.nextLine();

        System.out.print("enter your age: ");
        age=scanner.nextInt();
        scanner.nextLine();
        happyBirthday(name, age); //sending these variables to the method

        String bread;
        String cheese;
        System.out.print("Give your order of pizza, which bread do you want?: ");
        bread=scanner.nextLine();

        System.out.print("Do you want any cheese topping?(yes or no):");
        String choice=scanner.nextLine();
        if(choice.equalsIgnoreCase("yes")){
            System.out.print("which cheese do you want?");
            cheese=scanner.nextLine();
           bakePizza(bread, cheese);
        }
        else{
            bakePizza(bread);
        }

        scanner.close();
    } // static void because the method is being used in static above 
   
    static void happyBirthday(String name, int age){        //declaring the recieved variables again, data type should be correct
        System.out.printf("happy birthday %s\n", name);
        System.out.printf("You are %d years old now\n", age);
    }

     //overloaded methods = methods that share the same name, but different parameters
        //signature=name + parameter, signature cannot be same but name can 
        static void bakePizza(String bread){
            System.out.printf("Your %s pizza will be ready in 10 mins\n", bread);

        }
         static void bakePizza(String bread, String cheese){
            System.out.printf("Your %s %s pizza will be ready in 15 mins\n", bread, cheese);
        }

}