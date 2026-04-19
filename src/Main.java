import java.util.Scanner;

public class QuantityMeasurementApp {

    // ===== Enum for Units =====
    enum Unit {
        FEET(1.0),
        INCHES(1.0 / 12.0); // 1 inch = 1/12 feet

        private final double toFeetFactor;

        Unit(double toFeetFactor) {
            this.toFeetFactor = toFeetFactor;
        }

        public double toFeet(double value) {
            return value * toFeetFactor;
        }
    }

    // ===== Generic QuantityLength Class =====
    static class QuantityLength {

        private double value;
        private Unit unit;

        public QuantityLength(double value, Unit unit) {
            if (!isValidNumber(value)) {
                throw new IllegalArgumentException("Invalid numeric value");
            }
            if (unit == null) {
                throw new IllegalArgumentException("Unit cannot be null");
            }
            this.value = value;
            this.unit = unit;
        }

        public double toFeet() {
            return unit.toFeet(value);
        }

        // Equality check (after conversion)
        public boolean equals(QuantityLength other) {
            double epsilon = 0.0001;
            return Math.abs(this.toFeet() - other.toFeet()) < epsilon;
        }
    }

    // ===== Validation =====
    public static boolean isValidNumber(double value) {
        return !Double.isNaN(value) && !Double.isInfinite(value);
    }

    // ===== Simple Test Utility =====
    public static void assertTest(String name, boolean condition) {
        if (condition) {
            System.out.println("✅ PASS: " + name);
        } else {
            System.out.println("❌ FAIL: " + name);
        }
    }

    // ===== Main Method =====
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // ===== User Input =====
        System.out.print("Enter value 1: ");
        double v1 = sc.nextDouble();

        System.out.print("Enter unit 1 (FEET/INCHES): ");
        Unit u1 = Unit.valueOf(sc.next().toUpperCase());

        System.out.print("Enter value 2: ");
        double v2 = sc.nextDouble();

        System.out.print("Enter unit 2 (FEET/INCHES): ");
        Unit u2 = Unit.valueOf(sc.next().toUpperCase());

        // ===== Create Objects =====
        QuantityLength q1 = new QuantityLength(v1, u1);
        QuantityLength q2 = new QuantityLength(v2, u2);

        // ===== Compare =====
        boolean result = q1.equals(q2);

        System.out.println("Equality Result: " + result);

        // ===== TEST CASES (Full Coverage) =====
        System.out.println("\n===== RUNNING TESTS =====");

        // Same units
        assertTest("Same Feet",
                new QuantityLength(5, Unit.FEET)
                        .equals(new QuantityLength(5, Unit.FEET)));

        // Different values
        assertTest("Different Feet",
                !new QuantityLength(5, Unit.FEET)
                        .equals(new QuantityLength(6, Unit.FEET)));

        // Cross unit equality
        assertTest("Feet vs Inches Equal",
                new QuantityLength(1, Unit.FEET)
                        .equals(new QuantityLength(12, Unit.INCHES)));

        // Cross unit inequality
        assertTest("Feet vs Inches Not Equal",
                !new QuantityLength(1, Unit.FEET)
                        .equals(new QuantityLength(10, Unit.INCHES)));

        // Precision case
        assertTest("Precision Check",
                new QuantityLength(1.0000, Unit.FEET)
                        .equals(new QuantityLength(12.00001, Unit.INCHES)));

        // Invalid input
        try {
            new QuantityLength(Double.NaN, Unit.FEET);
            assertTest("Invalid Value", false);
        } catch (Exception e) {
            assertTest("Invalid Value", true);
        }

        sc.close();
    }
}