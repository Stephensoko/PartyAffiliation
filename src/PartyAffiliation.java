import java.util.Scanner;

public class PartyAffiliation {
    public static void main(String[] args) {

        // Ask for party letter
        // Use cascaded if to decide output

        Scanner in = new Scanner(System.in);

        System.out.print("Enter party affiliation (D, R, I): ");
        String choice = in.nextLine();

        if (choice.equalsIgnoreCase("D")) {
            System.out.println("You get a Democratic Donkey.");
        }
        else if (choice.equalsIgnoreCase("R")) {
            System.out.println("You get a Republican Elephant.");
        }
        else if (choice.equalsIgnoreCase("I")) {
            System.out.println("You get an Independent Person.");
        }
        else {
            System.out.println("You get Other.");
        }
    }
}
