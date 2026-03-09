import java.util.Scanner;

public class JavaMethodsAssignment {

    // -----------------------------
    // Problem 1: Random Number Generator
    // -----------------------------
    public static int randomBetweenOneAnd(int max) {
        return (int)(Math.random() * max) + 1;
    }

    // -----------------------------
    // Problem 2: Week of the Year Calculator
    // -----------------------------
    public static int weekOfYear(int dayOfYear) {
        return ((dayOfYear - 1) / 7) + 1;
    }

    // -----------------------------
    // Problem 3: Piggy Bank Change Calculator
    // -----------------------------
    public static void piggyBank(int pennies) {

        int quarters = pennies / 25;
        pennies = pennies % 25;

        int dimes = pennies / 10;
        pennies = pennies % 10;

        int nickels = pennies / 5;
        pennies = pennies % 5;

        System.out.println("Quarters: " + quarters);
        System.out.println("Dimes: " + dimes);
        System.out.println("Nickels: " + nickels);
        System.out.println("Pennies: " + pennies);
    }

    // -----------------------------
    // Problem 4: Mad Libs Generator
    // -----------------------------
    public static void madLibs(String name, String adjective, String noun) {
        System.out.println(name + " is very " + adjective + " and loves " + noun + ".");
    }

    // -----------------------------
    // MAIN METHOD
    // -----------------------------
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // ---- Problem 1 ----
        System.out.print("Enter max value for random number: ");
        int max = sc.nextInt();
        System.out.println("Random number: " + randomBetweenOneAnd(max));

        // ---- Problem 2 ----
        System.out.print("Enter day of the year: ");
        int day = sc.nextInt();
        System.out.println("Week of the year: " + weekOfYear(day));

        // ---- Problem 3 ----
        System.out.print("Enter number of pennies: ");
        int pennies = sc.nextInt();
        piggyBank(pennies);

        sc.nextLine(); // limpiar buffer

        // ---- Problem 4 ----
        System.out.print("Enter a name: ");
        String name = sc.nextLine();

        System.out.print("Enter an adjective: ");
        String adjective = sc.nextLine();

        System.out.print("Enter a noun: ");
        String noun = sc.nextLine();

        madLibs(name, adjective, noun);

        sc.close();
    }
}
