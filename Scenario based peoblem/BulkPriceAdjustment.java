import java.util.Arrays;
class BulkPriceAdjustment {
    static double[] computeDailyBalances(double initialCapital, double[] factors) {

        double[] balances = factors.clone();

        Arrays.parallelPrefix(balances, (a, b) -> a * b);
        for (int i = 0; i < balances.length; i++) {
            balances[i] *= initialCapital;
        }
        Arrays.stream(balances).forEach(value -> {
            if (!Double.isFinite(value)) {
                throw new ArithmeticException("Invalid balance");
            }
        });
        return balances;
    }
    public static void main(String[] args) {
        double initialCapital = 10000.0;
        double[] factors = {1.01, 0.99, 1.02};
        double[] result = computeDailyBalances(initialCapital, factors);
        System.out.println("Initial Capital: " + initialCapital);
        System.out.println("Daily Factors: " + Arrays.toString(factors));
        System.out.println("Daily Balances:");
        for (int i = 0; i < result.length; i++) {
            System.out.printf("Day %d: %.2f%n", i + 1, result[i]);
        }
    }
}
