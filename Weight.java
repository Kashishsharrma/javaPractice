import java.util.Scanner;
public class Weight {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double weight;
        double newWeight;
        int choice;

        System.out.println("1: Covert lbs to kgs");
        System.out.println("2: Covert kgs to lbs");

        System.out.print("Choose an option: ");
        choice=scanner.nextInt();

        if(choice==1){
        System.out.print("Enter the weight in lbs: ");
        weight =scanner.nextDouble(); 
        newWeight=weight*0.453592;
        System.out.print("Your weight in kgs is: "+newWeight+" kgs");
        }
        else if(choice==2){
        System.out.print("Enter the weight in kgs: ");
        weight =scanner.nextDouble(); 
        newWeight=weight/0.453592;
        System.out.print("Your weight in lbs is: "+newWeight+" lbs"); 
        }
        else{
            System.out.println("Invalid choice!");
        }
        scanner.close();
    }
}


