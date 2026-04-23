import java.util.Scanner;
public class Array {
    public static void main(String[] args) {
        //array=a collection of values of the same data type
        //  think of it as a variable that can store more than 1 variable
        Scanner scanner=new Scanner(System.in);
        // String[] foods=new String[3];

        String [] foods;
        int size;
        System.out.print("what number of food do you want? ");
        size=scanner.nextInt();

        scanner.nextLine(); //clearing the scanner because firs we took int thwn we have to take string

        foods=new String[size];
        
        for(int i=0; i<foods.length;i++){
            System.out.print("Enter a food: ");
            foods[i]=scanner.nextLine();
        }
        for(String food:foods){
            System.out.println(food);
        }
        System.out.print("enter a fruit to search for: ");
        String target=scanner.nextLine();
        boolean isFound=false;
        for(int i=0; i<foods.length; i++){
            if (foods[i].equals(target)){
                System.out.print("element found at index: "+ i);
                isFound=true;
                break;
            }
        }
        if(!isFound){
                System.out.print("Element not found!");
            }
        scanner.close();
    }    
}
