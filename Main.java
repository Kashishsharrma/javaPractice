import java.util.Scanner;
public static void main(String[] args){
Scanner scanner = new Scanner(System.in);

double radius;
double circumference;
double area;
double volume;

System.out.print("Enter the radius: ");
radius=scanner.nextDouble();

circumference =2*Math.PI*Math.pow(radius, 2);
area=Math.PI*Math.pow(radius, 2);
volume=4.0/3.0 * Math.PI * Math.pow(radius,3);

System.out.println("The circumference is: "+ circumference);
System.out.println("The area is: "+ area);
System.out.println("The volume is: "+ volume);

scanner.close();
}


/*Random-will generate random numbers, can be used in rolling a dice, heads 
or tails. random object is made, package is imported
public class Main {
    public static void main(String[] args) {
        
        Random random = new Random();
        
        int number;
        boolean isHeads;

        number = random.nextInt(1, 7);
        
        isHeads = random.nextBoolean();

        System.out.println(number);
        
        if(isHeads){
            System.out.println("HEADS");
        }
        else{
            System.out.println("TAILS");
        }
    }
}
*/