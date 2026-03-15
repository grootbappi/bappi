package Lecture;

public class SumB {
    /* Method: sumB to Calculate the sum of numbers from 1 to n
     * Strategy: Use two nested loops to simulate repeated counting */

    public static long sumB(int n) {
        long sum = 0;        // Variable to store the total sum
        for (int i = 1; i <= n; i++) {        // Outer loop runs n times
            for (int j = 1; j <= i; j++) {    // Inner loop runs i times
                sum++;                        // Increase sum by 1 each time
            }
        }
        return sum;                         // Return the final value
    }

    // Main method to test this algorithm individually
    public static void main(String[] args) {
        int n = 10000;                        // Test input
        long start = System.nanoTime();       // Start time measurement
        long result = sumB(n);                // Execute algorithm
        long end = System.nanoTime();        // End time measurement

        // Print the result
        System.out.println("SumB Result: " + result);

        // Print execution time
        System.out.println("Execution Time: " + (end - start) + " nanoseconds");
    }
}
