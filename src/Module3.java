import java.util.Arrays;

public class Module3 {

    public static int[] buildPrefix(int[] weights) {
        int[] prefix = new int[weights.length];
        int running = 0;
        for (int i = 0; i < weights.length; i++) {
            running += weights[i];
            prefix[i] = running;
        }
        return prefix;
    }

    public static boolean hasPairSumSorted(int[] sortedWeights, int target) {
        int left = 0;
        int right = sortedWeights.length - 1;
        while (left < right) {
            int sum = sortedWeights[left] + sortedWeights[right];
            if (sum == target) {
                return true;
            }
            if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        return false;
    }

    public static int maxWindowWeight(int[] weights, int windowSize) {
        if (weights.length < windowSize || windowSize <= 0) {
            return 0;
        }
        int windowSum = 0;
        for (int i = 0; i < windowSize; i++) {
            windowSum += weights[i];
        }
        int best = windowSum;
        for (int i = windowSize; i < weights.length; i++) {
            windowSum += weights[i] - weights[i - windowSize];
            if (windowSum > best) {
                best = windowSum;
            }
        }
        return best;
    }

    public static int[] frequencyArray(int[] codes, int maxCode) {
        int[] freq = new int[maxCode + 1];
        for (int code : codes) {
            if (code >= 0 && code <= maxCode) {
                freq[code]++;
            }
        }
        return freq;
    }

    public static void printSummary(int[] weights, int[] codes, int capacity) {
        int[] sorted = Arrays.copyOf(weights, weights.length);
        Arrays.sort(sorted);
        int[] freq = frequencyArray(codes, 9);

        System.out.println("=== Module 3: Arrays, Strings & Patterns ===");
        System.out.println("Prefix sums: " + Arrays.toString(buildPrefix(weights)));
        System.out.println("Two-pointer pair == " + capacity + " (sorted): "
                + hasPairSumSorted(sorted, capacity));
        System.out.println("Max sliding window (size 2): " + maxWindowWeight(weights, 2));
        System.out.println("Item code 3 count: " + freq[3]);
    }
}

