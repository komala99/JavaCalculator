import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        //JAVA CALCULATOR PROGRAM.
        Scanner scanner = new Scanner(System.in);


        int choice = 0;

        while (choice != 6) {
            displayMenu();

            System.out.println("Enter your choice");


            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
            } else {
                System.out.println("Invalid input! Enter a number.");
                scanner.next();
                continue;
            }
            if (choice == 6) {
                System.out.println("Exiting calculator...");
                break;
            }
            if (choice < 1 || choice > 5) {
                System.out.println("Invalid choice! Please select 1 to 6.");
                continue;
            }

            double number1 = getNumber(scanner);
            double number2 = getNumber(scanner);
            performOperation(choice,number1,number2);



        }


        scanner.close();

    }

    static double add(double a, double b) {
        return a + b;
    }

    static double sub(double a, double b) {
        return a - b;
    }

    static double mul(double a, double b) {
        return a * b;
    }

    static double div(double a, double b) {
        return a / b;
    }

    static double mod(double a, double b) {
        return a % b;
    }
    /**
     * Displays the calculator menu.
     */

    static void displayMenu() {
        // Your menu statements here
        System.out.println("===== JAVA CALCULATOR =====");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");
        System.out.println("5. Modulus");
        System.out.println("6. Exit");
    }
    /**
     * Reads and validates a numeric input from the user.
     */

    static double getNumber(Scanner scanner) {
        while (true) {
            System.out.println("Enter a number:");

            if (scanner.hasNextDouble()) {
                return scanner.nextDouble();
            } else {
                System.out.println("Invalid input! Please enter a valid number.");
                scanner.next();
            }
        }
    }
    /**
     * Performs the selected arithmetic operation.
     */
    static void performOperation(int choice, double number1, double number2) {
        // Switch statement here
        switch (choice) {
            case 1:
                System.out.printf("Addition: %.2f%n" ,add(number1, number2));
                break;
            case 2:
                System.out.printf("Subtraction: %.2f%n" , sub(number1, number2));
                break;
            case 3:
                System.out.printf("Multiplication: %.2f%n" , mul(number1, number2));
                break;
            case 4:
                if (number2 == 0) {
                    System.out.println("Division is not possible with zero.");
                } else {

                    System.out.printf("Division: %.2f%n" , div(number1, number2));

                }
                break;
            case 5:
                if (number2 == 0) {
                    System.out.println("Cannot calculate modulus with zero.");
                } else {

                    System.out.printf("Modulus: %.2f%n" , mod(number1, number2));
                }
                break;


            default:
                System.out.println("Invalid choice");


        }
    }
}