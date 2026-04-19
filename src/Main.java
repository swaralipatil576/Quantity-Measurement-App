import java.util.Scanner;

class QuantityMeasurementApp {

    // Method to check if input is numeric
    public static boolean isNumeric(String input) {
        try {
            Double.parseDouble(input);
            return false;
        } catch (NumberFormatException e) {
            return true;
        }
    }

    // Method to compare two values in feet
    public static boolean areEqual(double value1, double value2) {
        // Using tolerance for floating point comparison
        double epsilon = 0.0001;
        return Math.abs(value1 - value2) < epsilon;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first value in feet: ");
        String input1 = scanner.nextLine();

        System.out.print("Enter second value in feet: ");
        String input2 = scanner.nextLine();

        // Validate inputs
        if (isNumeric(input1) || isNumeric(input2)) {
            System.out.println("Error: Please enter valid numeric values.");
            return;
        }

        double value1 = Double.parseDouble(input1);
        double value2 = Double.parseDouble(input2);

        // Compare values
        boolean result = areEqual(value1, value2);

        // Output result
        if (result) {
            System.out.println("Result: The two values are equal.");
        } else {
            System.out.println("Result: The two values are NOT equal.");
        }

        scanner.close();
    }
}