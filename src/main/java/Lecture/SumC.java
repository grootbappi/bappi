package Lecture;

public class SumC {

    /* Method: sumC to Calculate the sum of integers from 1 to n
     * Strategy: Use the mathematical formula n(n + 1) / 2 */

    public static long sumC(int n) {
        // Apply the formula and return the result
        return (long) n * (n + 1) / 2;
    }

    // Main method to test this algorithm individually
    public static void main(String[] args) {
        int n = 10000;                        // Test input
        long start = System.nanoTime();       // Start time measurement
        long result = sumC(n);                // Execute algorithm
        long end = System.nanoTime();        // End time measurement

        // Print the result
        System.out.println("SumB Result: " + result);

        // Print execution time
        System.out.println("Execution Time: " + (end - start) + " nanoseconds");
    }
}

