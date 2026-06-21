import java.util.Scanner;

/**
 * Console Calculator
 * Supports +, -, *, /, % with basic error handling
 * (division by zero, invalid input).
 */
public class Calculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Console Calculator ===");
        System.out.println("Operations: + - * / %   |  type 'exit' to quit\n");

        while (true) {
            System.out.print("Enter expression (e.g. 5 + 3): ");
            String line = scanner.nextLine().trim();

            if (line.equalsIgnoreCase("exit")) {
                System.out.println("Goodbye!");
                break;
            }

            if (line.isEmpty()) {
                continue;
            }

            String[] tokens = line.split("\\s+");
            if (tokens.length != 3) {
                System.out.println("Error: please use format <number> <operator> <number>\n");
                continue;
            }

            try {
                double a = Double.parseDouble(tokens[0]);
                String op = tokens[1];
                double b = Double.parseDouble(tokens[2]);
                double result = calculate(a, op, b);
                System.out.println("Result: " + formatResult(result) + "\n");
            } catch (NumberFormatException e) {
                System.out.println("Error: invalid number format\n");
            } catch (ArithmeticException e) {
                System.out.println("Error: " + e.getMessage() + "\n");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage() + "\n");
            }
        }

        scanner.close();
    }

    static double calculate(double a, String op, double b) {
        switch (op) {
            case "+":
                return a + b;
            case "-":
                return a - b;
            case "*":
                return a * b;
            case "/":
                if (b == 0) {
                    throw new ArithmeticException("division by zero");
                }
                return a / b;
            case "%":
                if (b == 0) {
                    throw new ArithmeticException("modulo by zero");
                }
                return a % b;
            default:
                throw new IllegalArgumentException("unknown operator '" + op + "'");
        }
    }

    static String formatResult(double result) {
        if (result == Math.floor(result) && !Double.isInfinite(result)) {
            return String.valueOf((long) result);
        }
        return String.valueOf(result);
    }
}
