import java.util.Scanner;

// Java Calculator Application
public class Calculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Variables to store numbers and result
        double num1, num2, result = 0;
        int choice;
        System.out.println("       JAVA CALCULATOR");

        // Repeat the calculator menu
        while (true) {

            System.out.println("\n MENU ");
            System.out.println("1. Addition (+)");
            System.out.println("2. Subtraction (-)");
            System.out.println("3. Multiplication (*)");
            System.out.println("4. Division (/)");
            System.out.println("5. Modulus (%)");
            System.out.println("6. Square");
            System.out.println("7. Cube");
            System.out.println("8. Square Root");
            System.out.println("9. Exit");

            System.out.print("\nEnter your choice: ");
            choice = sc.nextInt();

            // Exit the calculator
            if (choice == 9) {
                System.out.println("Thank you for using Calculator!");
                break;
            }

            // Check valid menu choice
            if (choice < 1 || choice > 9) {
                System.out.println("Invalid choice! Try again.");
                continue;
            }

            // Get first number from user
            System.out.print("Enter first number: ");
            num1 = sc.nextDouble();

            // Get second number for operations needing two numbers
            if (choice >= 1 && choice <= 5) {
                System.out.print("Enter second number: ");
                num2 = sc.nextDouble();
            } else {
                num2 = 0;
            }

            // Perform calculation based on user choice
            switch (choice) {

                case 1:
                    result = num1 + num2;
                    System.out.println("Addition Result: " + result);
                    break;

                case 2:
                    result = num1 - num2;
                    System.out.println("Subtraction Result: " + result);
                    break;

                case 3:
                    result = num1 * num2;
                    System.out.println("Multiplication Result: " + result);
                    break;

                case 4:
                    if (num2 == 0) {
                        System.out.println("Error! Division by zero is not allowed.");
                    } else {
                        result = num1 / num2;
                        System.out.println("Division Result: " + result);
                    }
                    break;

                case 5:
                    if (num2 == 0) {
                        System.out.println("Error! Modulus by zero is not allowed.");
                    } else {
                        result = num1 % num2;
                        System.out.println("Modulus Result: " + result);
                    }
                    break;

                case 6:
                    result = num1 * num1;
                    System.out.println("Square Result: " + result);
                    break;

                case 7:
                    result = num1 * num1 * num1;
                    System.out.println("Cube Result: " + result);
                    break;

                case 8:
                    if (num1 < 0) {
                        System.out.println("Error! Negative number has no real square root.");
                    } else {
                        result = Math.sqrt(num1);
                        System.out.println("Square Root Result: " + result);
                    }
                    break;
            }

            System.out.println("-----------------");
        }

        // Close Scanner
        sc.close();
    }
}
