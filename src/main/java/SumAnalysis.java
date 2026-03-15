

public class SumAnalysis {

    public static long sumA(int n) {
        long sum = 0;                   // Variable to store the cumulative sum
        for (int i = 1; i <= n; i++) {  // Loop from 1 up to n
            sum += i;}                  // Add the current number to the sum
        return sum;                     // Return the final calculated sum
    }

    public static long sumB(int n) {
        long sum = 0;                         // Variable to store the total sum
        for (int i = 1; i <= n; i++) {        // Outer loop runs n times
            for (int j = 1; j <= i; j++) {    // Inner loop runs i times
                sum++;                        // Increase sum by 1 each time
            }
        }
        return sum;                         // Return the final value
    }

    public static long sumC(int n) {
        return (long) n * (n + 1) / 2;
    }

    public static void main(String[] args) {

        // Test values required in the scenario
        int[] values = {1, 10, 100, 1000, 10000, 100000, 1000000};

        // Print table heading
        System.out.println("---------------------------------------------------------------");
        System.out.printf("%-10s %-15s %-15s %-15s%n", "n", "sumA(ns)", "sumB(ns)", "sumC(ns)");
        System.out.println("---------------------------------------------------------------");

        // Test each value of n
        for (int n : values) {

            // Measure execution time for sumA
            long startA = System.nanoTime();
            long resultA = sumA(n);
            long endA = System.nanoTime();
            long timeA = endA - startA;

            // Measure execution time for sumB
            long startB = System.nanoTime();
            long resultB = sumB(n);
            long endB = System.nanoTime();
            long timeB = endB - startB;

            // Measure execution time for sumC
            long startC = System.nanoTime();
            long resultC = sumC(n);
            long endC = System.nanoTime();
            long timeC = endC - startC;

            // Print row in the table
            System.out.printf("%-10d %-15d %-15d %-15d%n", n, timeA, timeB, timeC);
        }
    }
}