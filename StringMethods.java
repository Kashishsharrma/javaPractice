import java.util.Scanner;

public class StringMethods{
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String name = scanner.nextLine();

        // Uppercase
        System.out.print("Do you want to convert it to UPPERCASE? (yes/no): ");
        String choice = scanner.nextLine();
        if (choice.equalsIgnoreCase("yes")) {
            name = name.toUpperCase();
            System.out.println("Result: " + name);
        }

        // Lowercase
        System.out.print("Do you want to convert it to lowercase? (yes/no): ");
        choice = scanner.nextLine();
        if (choice.equalsIgnoreCase("yes")) {
            name = name.toLowerCase();
            System.out.println("Result: " + name);
        }

        // Trim
        System.out.print("Do you want to trim spaces? (yes/no): ");
        choice = scanner.nextLine();
        if (choice.equalsIgnoreCase("yes")) {
            name = name.trim();
            System.out.println("Result: " + name);
        }

        // Replace
        System.out.print("Do you want to replace a character? (yes/no): ");
        choice = scanner.nextLine();
        if (choice.equalsIgnoreCase("yes")) {

            System.out.print("Enter character to replace: ");
            char oldChar = scanner.next().charAt(0);

            System.out.print("Enter new character: ");
            char newChar = scanner.next().charAt(0);

            name = name.replace(oldChar, newChar);
            System.out.println("Result: " + name);

            scanner.nextLine(); 
        }

        // Length
        int length = name.length();
        System.out.println("Length of string: " + length);

        // Character at index
        System.out.print("Enter index to find character: ");
        int index = scanner.nextInt();
        System.out.println("Character at that index: " + name.charAt(index));

        // First index
        System.out.print("Enter a letter to find its FIRST index: ");
        char firstLetter = scanner.next().charAt(0);
        int firstIndex = name.indexOf(firstLetter);
        System.out.println("First index: " + firstIndex);

        // Last index
        System.out.print("Enter a letter to find its LAST index: ");
        char lastLetter = scanner.next().charAt(0);
        int lastIndex = name.lastIndexOf(lastLetter);
        System.out.println("Last index: " + lastIndex);

        scanner.close();
    }
}

//equalsIgnoreCase = ignores the case used, eg: yes can be written as, Yes, YES,yEs, will be considered yes.
//choice was yes, choice.equalsIgnoreCase was applied on yes

//some more methods:
/* isEmpty(), contains(), equals()-does not account for case senstitvity, these all are boolean */