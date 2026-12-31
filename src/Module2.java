public class Module2 {

    public static int sumRecursive(int[] arr, int index) {
        if (index == arr.length) {
            return 0;
        }
        return arr[index] + sumRecursive(arr, index + 1);
    }

    public static long powerRecursive(long base, int exp) {
        if (exp == 0) {
            return 1;
        }
        if (exp % 2 == 0) {
            long half = powerRecursive(base, exp / 2);
            return half * half;
        }
        return base * powerRecursive(base, exp - 1);
    }

    public static boolean isPalindrome(String s, int left, int right) {
        if (left >= right) {
            return true;
        }
        if (s.charAt(left) != s.charAt(right)) {
            return false;
        }
        return isPalindrome(s, left + 1, right - 1);
    }

    public static int countSubsetsWithinCapacity(int[] weights, int idx, int currentSum, int cap) {
        if (currentSum > cap) {
            return 0;
        }
        if (idx == weights.length) {
            return 1;
        }
        int include = countSubsetsWithinCapacity(weights, idx + 1, currentSum + weights[idx], cap);
        int exclude = countSubsetsWithinCapacity(weights, idx + 1, currentSum, cap);
        return include + exclude;
    }

    public static long fibMemo(int n, long[] memo) {
        if (n <= 1) {
            return n;
        }
        if (memo[n] != -1) {
            return memo[n];
        }
        memo[n] = fibMemo(n - 1, memo) + fibMemo(n - 2, memo);
        return memo[n];
    }

    public static void printSummary(int[] weights, String batchCode, int boxCapacity) {
        long[] memo = new long[8];
        for (int i = 0; i < memo.length; i++) {
            memo[i] = -1;
        }
        System.out.println("=== Module 2: Recursion & Memoisation ===");
        System.out.println("Recursive total weight: " + sumRecursive(weights, 0));
        System.out.println("Fast power 2^5: " + powerRecursive(2, 5));
        System.out.println("Batch code \"" + batchCode + "\" palindrome? "
                + isPalindrome(batchCode, 0, batchCode.length() - 1));
        System.out.println("Subsets <= " + boxCapacity + ": "
                + countSubsetsWithinCapacity(weights, 0, 0, boxCapacity));
        System.out.println("Memoised fib(7) (dispatch slots): " + fibMemo(7, memo));
    }
}

