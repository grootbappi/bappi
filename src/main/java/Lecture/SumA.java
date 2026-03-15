package Lecture;

public class SumA {
    /* Method: sumA to Calculate the sum of all integers from 1 to n
     * Strategy: Use a single loop and keep adding each number */

    public static long sumA(int n) {
        long sum = 0;    // Variable to store the cumulative sum
        for (int i = 1; i <= n; i++) { // Loop from 1 up to n
            sum += i;}                  // Add the current number to the sum
        return sum;                     // Return the final calculated sum
    }

    // Main method to test this class independently
    public static void main(String[] args) {
        int n = 10000;                         // Test value
        long start = System.nanoTime();        // Record start time
        long result = sumA(n);                 // Call the algorithm
        long end = System.nanoTime();          // Record end time

        // Display result
        System.out.println("SumA Result: " + result);

        // Display execution time
        System.out.println("Execution Time: " + (end - start) + " nanoseconds");
    }
}
