import java.util.Scanner;
public class compound {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double principal;
        double interest;
        int timeCompounded;
        int years;
        double compoundInterest;
        double amount;

        System.out.print("Enter the principal amount: ");
        principal=scanner.nextDouble();

        System.out.print("Enter the rate of interest (in %): ");
        interest=scanner.nextDouble() / 100;

        System.out.print("How is the time compounded?: ");
        timeCompounded=scanner.nextInt();

        System.out.print("Enter the total years: ");
        years=scanner.nextInt();

        amount=principal*Math.pow(1+interest/timeCompounded, timeCompounded*years);
        compoundInterest=amount-principal;
        
        System.out.print("The amount after "+years+" years is " +amount+", and the compound interest is " +compoundInterest);

        scanner.close();
    }
}
