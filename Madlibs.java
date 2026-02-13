import java.util.Scanner;

public class Madlibs {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String adjective1;
        String noun1;
        String noun2;
        String verb1;
        String adjective2;
        String verb2;
        String adjective3;


        System.out.print("Enter an adjective (describing something): ");
        adjective1 = scanner.nextLine();
        System.out.print("Enter a noun (a name of an animal): ");
        noun1 = scanner.nextLine();
        System.out.print("Enter a noun (person's name): ");
        noun2 = scanner.nextLine();
        System.out.print("Enter a verb (ending with -ed): ");
        verb1 = scanner.nextLine();
        System.out.print("Enter an adjective (describing): ");
        adjective2 = scanner.nextLine();
        System.out.print("Enter an adjective (describing): ");
        adjective3 = scanner.nextLine();


        System.out.println("\nToday, I went to the best sushi place called " + adjective1 + " " + noun1 + ".");
        System.out.println("There I met with " + noun2 + " and he " + verb1 + " me.");
        System.out.println("I was " + adjective2 + " because of it.");
        System.out.println("The dinner was " + adjective3 + " so I went home.");

        scanner.close();
    }
}
