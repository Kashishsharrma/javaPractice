import java.util.Scanner;
public class quiz {
    public static void main(String[] args) {
        //questions array[]

        String [] questions={"What is the main function of a router?",
                             "wWhich part of the coomputer is comsidered the brain?",
                             "What year was facebook launched?",
                             "Who is the father of computer?",
                             "What was the first programming language?"};

        //options array [] []

        String [][]options={{"1. Storing Files", "2. Encrypting data", "2. Directing internet traffic", "4. Managing passwords"},
                            {"1. CPU", "2. Hard Drive", "3. RAM", "4. GPU"},
                            {"1. 2000", "2. 2004", "3. 2006", "4. 2008"},
                            {"1. Steve jobs", "2. Bill Gates", "3. Alan Turing", "4. Charles Babbage"},
                            {"1. COBOL", "2. C", "3. FORTRAN", "4. Assembly"}};

        int[] answers={3,1,2,4,3};

        //declare variables
        int score=0;
        int guess;

        Scanner scanner=new Scanner(System.in);

        System.out.println("Welcome to the quiz game!");

        //question (loop)
        for(int i=0; i<questions.length; i++){
            System.out.println(questions[i]);
            for(String option:options[i]){
           // options
                System.out.println(option);
            }
           //get answer from user
           System.out.print("Enter your answer: ");
           guess=scanner.nextInt();

           //check our guess
           if(guess==answers[i]){
            System.out.println("Correct!");
            score++;
           }
           else{
            System.out.println("Wrong answer!");
           }
        }

        //display final score
        System.out.println("Your final score is "+score+" out of "+questions.length);

        scanner.close();
    }
}
