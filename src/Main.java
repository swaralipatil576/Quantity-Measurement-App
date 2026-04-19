public class QuantityMeasurementApp {

    // ===== Feet Class =====
    static class Feet {
        private double value;

        public Feet(double value) {
            this.value = value;
        }

        public double getValue() {
            return value;
        }

        public static boolean areEqual(Feet f1, Feet f2) {
            double epsilon = 0.0001;
            return Math.abs(f1.getValue() - f2.getValue()) < epsilon;
        }
    }

    // ===== Inches Class =====
    static class Inches {
        private double value;

        public Inches(double value) {
            this.value = value;
        }

        public double getValue() {
            return value;
        }

        public static boolean areEqual(Inches i1, Inches i2) {
            double epsilon = 0.0001;
            return Math.abs(i1.getValue() - i2.getValue()) < epsilon;
        }
    }

    // ===== Validation =====
    public static boolean isValidNumber(double value) {
        return !Double.isNaN(value) && !Double.isInfinite(value);
    }

    // ===== Compare Feet =====
    public static boolean compareFeet(double v1, double v2) {
        if (!isValidNumber(v1) || !isValidNumber(v2)) {
            throw new IllegalArgumentException("Invalid Feet values");
        }
        Feet f1 = new Feet(v1);
        Feet f2 = new Feet(v2);
        return Feet.areEqual(f1, f2);
    }

    // ===== Compare Inches =====
    public static boolean compareInches(double v1, double v2) {
        if (!isValidNumber(v1) || !isValidNumber(v2)) {
            throw new IllegalArgumentException("Invalid Inches values");
        }
        Inches i1 = new Inches(v1);
        Inches i2 = new Inches(v2);
        return Inches.areEqual(i1, i2);
    }

    // ===== Simple Test Utility =====
    public static void assertTest(String testName, boolean condition) {
        if (condition) {
            System.out.println("✅ PASS: " + testName);
        } else {
            System.out.println("❌ FAIL: " + testName);
        }
    }

    // ===== Main Method =====
    public static void main(String[] args) {

        // ===== Hardcoded Values =====
        double feet1 = 5.0;
        double feet2 = 5.00001;

        double inches1 = 12.0;
        double inches2 = 12.0;

        // ===== Actual Use Case Execution =====
        boolean feetResult = compareFeet(feet1, feet2);
        boolean inchesResult = compareInches(inches1, inches2);

        System.out.println("Feet Equal: " + feetResult);
        System.out.println("Inches Equal: " + inchesResult);

        System.out.println("\n===== RUNNING TEST CASES =====");

        // ===== Feet Test Cases =====
        assertTest("Same Feet", compareFeet(5.0, 5.0));
        assertTest("Different Feet", !compareFeet(5.0, 6.0));
        assertTest("Feet Within Tolerance", compareFeet(5.0000, 5.00001));

        try {
            compareFeet(Double.NaN, 5.0);
            assertTest("Invalid Feet", false);
        } catch (Exception e) {
            assertTest("Invalid Feet", true);
        }

        // ===== Inches Test Cases =====
        assertTest("Same Inches", compareInches(12.0, 12.0));
        assertTest("Different Inches", !compareInches(12.0, 10.0));
        assertTest("Inches Within Tolerance", compareInches(12.0000, 12.00001));

        try {
            compareInches(Double.POSITIVE_INFINITY, 10.0);
            assertTest("Invalid Inches", false);
        } catch (Exception e) {
            assertTest("Invalid Inches", true);
        }
    }
}