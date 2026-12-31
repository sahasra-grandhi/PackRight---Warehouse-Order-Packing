import java.util.Scanner;

public class PackRight {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of orders: ");
        int n = sc.nextInt();
        int[] weights = new int[n];
        int[] deadlines = new int[n];
        int[] itemCodes = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Order " + (i + 1) + " weight, deadline, itemCode(0-9): ");
            weights[i] = sc.nextInt();
            deadlines[i] = sc.nextInt();
            itemCodes[i] = sc.nextInt();
        }

        System.out.print("Enter box/truck capacity: ");
        int capacity = sc.nextInt();

        System.out.print("Enter batch tag string (no spaces): ");
        String batchCode = sc.next();

        System.out.println("\n1. Module 1  2. Module 2  3. Module 3  4. Run All");
        System.out.print("Choice: ");
        int choice = sc.nextInt();

        if (choice == 1 || choice == 4) {
            Module1.printSummary(weights, deadlines);
        }
        if (choice == 2 || choice == 4) {
            Module2.printSummary(weights, batchCode, capacity);
        }
        if (choice == 3 || choice == 4) {
            Module3.printSummary(weights, itemCodes, capacity);
        }
        sc.close();
    }
}
