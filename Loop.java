import java.util.Scanner;
public class Loop {
    /**
     * @param args
     */
    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in);

        // String name="";
        // while(name.isEmpty()){
        //     System.out.print("Enter your name: ");
        //     name=scanner.nextLine();
        // }
        //the loop will go on until the condition is not true
        // System.out.println("hello " +name);

        //infinite loop
        /*
        while(1==1){
        System.out.print("Im stuck in loop");
        }
        */

        int rows;
        int columns;
        char symbol;

        System.out.print("enter the number of rows: ");
        rows=scanner.nextInt();

        System.out.print("enter the number of columns: ");
        columns=scanner.nextInt();

        System.out.print("enter the symbol: ");
        symbol=scanner.next().charAt(0);

        for(int i=0; i<rows;i++){
            for(int j=0; j<columns;j++){
                System.out.print(symbol);
            }
            System.out.println();
        }
        scanner.close();
    }
}

//do while loop
// do a code first then check the condition in the end
//for loop = execute some code a certain amount of times
//for(initialization; condition; inc or decrement) could be i+=2(inc by 2), etc
