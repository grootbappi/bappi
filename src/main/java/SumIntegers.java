

public class SumIntegers     {

    /* Method: sumA to Calculate the sum of all integers from 1 to n
     * Strategy: Use a single loop and keep adding each number */
    public static long sumA(int n) {
        long sum = 0;    // Variable to store the cumulative sum
        for (int i = 1; i <= n; i++) { // Loop from 1 up to n
            sum += i;}                  // Add the current number to the sum
        return sum;                     // Return the final calculated sum
    }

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

    /* Method: sumC to Calculate the sum of integers from 1 to n
     * Strategy: Use the mathematical formula n(n + 1) / 2 */
    public static long sumC(int n) {
        // Apply the formula and return the result
        return (long) n * (n + 1) / 2;
    }

    // Main method to tests all three algorithms and compares their execution time
    public static void main(String[] args) {
        int n = 10000;                       // Test input value

        // Test Algorithm A
        long startA = System.nanoTime();       // Start timing
        long resultA = sumA(n);           // Call algorithm A
        long endA = System.nanoTime();         // End timing

        // Test Algorithm B
        long startB = System.nanoTime();       // Start timing
        long resultB = sumB(n);           // Call algorithm B
        long endB = System.nanoTime();         // End timing

        // Test Algorithm C
        long startC = System.nanoTime();       // Start timing
        long resultC = sumC(n);           // Call algorithm C
        long endC = System.nanoTime();         // End timing

        // Display the results returned by each algorithm
        System.out.println("Results:");
        System.out.println("SumA = " + resultA);
        System.out.println("SumB = " + resultB);
        System.out.println("SumC = " + resultC);

        // Display the execution time for each algorithm
        System.out.println("\nExecution Time (nanoseconds):");
        System.out.println("SumA Time: " + (endA - startA));
        System.out.println("SumB Time: " + (endB - startB));
        System.out.println("SumC Time: " + (endC - startC));
    }
}
