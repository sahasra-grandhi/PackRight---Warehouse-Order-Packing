import java.util.Arrays;

public class Module1 {

    public static boolean isFeasible(int n, int maxOperations) {
        long ops = (long) n * (long) n;
        return ops <= maxOperations;
    }

    public static int bruteForceRangeSum(int[] weights, int left, int right) {
        int sum = 0;
        for (int i = left; i <= right; i++) {
            sum += weights[i];
        }
        return sum;
    }

    public static int optimisedRangeSum(int[] prefix, int left, int right) {
        if (left == 0) {
            return prefix[right];
        }
        return prefix[right] - prefix[left - 1];
    }

    public static int countPairConflictsBrute(int[] deadlines, int limit) {
        int conflicts = 0;
        for (int i = 0; i < deadlines.length; i++) {
            for (int j = i + 1; j < deadlines.length; j++) {
                if (Math.abs(deadlines[i] - deadlines[j]) <= limit) {
                    conflicts++;
                }
            }
        }
        return conflicts;
    }

    public static void printSummary(int[] weights, int[] deadlines) {
        int[] prefix = Module3.buildPrefix(weights);
        int brute = bruteForceRangeSum(weights, 0, weights.length - 1);
        int fast = optimisedRangeSum(prefix, 0, weights.length - 1);
        int conflicts = countPairConflictsBrute(deadlines, 1);

        System.out.println("=== Module 1: Complexity & Feasibility ===");
        System.out.println("Weights: " + Arrays.toString(weights));
        System.out.println("Feasible for O(n^2) under 1e7 ops? " + isFeasible(weights.length, 10_000_000));
        System.out.println("Brute total weight O(n): " + brute + " | Prefix O(1): " + fast);
        System.out.println("Deadline conflict pairs O(n^2): " + conflicts);
    }
}
