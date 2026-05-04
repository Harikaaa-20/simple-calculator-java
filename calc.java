import java.util.Scanner;

public class Calculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=================================");
        System.out.println("       Simple Java Calculator    ");
        System.out.println("=================================");

        while (true) {
            System.out.println("\nOperations: + | - | * | / | % | exit");
            System.out.print("Enter first number: ");

            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("exit")) break;

            double num1;
            try {
                num1 = Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Try again.");
                continue;
            }

            System.out.print("Enter operator (+, -, *, /, %): ");
            String operator = scanner.nextLine().trim();

            if (!operator.matches("[+\\-*/%]")) {
                System.out.println("Invalid operator. Try again.");
                continue;
            }

            System.out.print("Enter second number: ");
            double num2;
            try {
                num2 = Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Try again.");
                continue;
            }

            double result;
            switch (operator) {
                case "+": result = num1 + num2; break;
                case "-": result = num1 - num2; break;
                case "*": result = num1 * num2; break;
                case "/":
                    if (num2 == 0) { System.out.println("Error: Division by zero."); continue; }
                    result = num1 / num2; break;
                case "%":
                    if (num2 == 0) { System.out.println("Error: Division by zero."); continue; }
                    result = num1 % num2; break;
                default: continue;
            }

            // Clean output — show int if no decimal needed
            if (result == (long) result)
                System.out.printf("Result: %.0f %s %.0f = %.0f%n", num1, operator, num2, result);
            else
                System.out.printf("Result: %s %s %s = %s%n", format(num1), operator, format(num2), format(result));
        }

        System.out.println("\nGoodbye!");
        scanner.close();
    }

    static String format(double n) {
        return n == (long) n ? String.valueOf((long) n) : String.valueOf(n);
    }
}
