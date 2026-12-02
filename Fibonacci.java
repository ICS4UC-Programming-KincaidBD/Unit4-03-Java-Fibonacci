
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 * This program calculates the Fibonacci sequence using recursion,
 * using the data fetched from the input file.
 * Then outputs the Fibonacci numbers to the output file
 * alongside the corresponding input number given.
 *
 * @author KincaidBD
 * @since 2026-12-02
 * @version 1.0
 */

class Fibonacci {
    /**
     * Calculates the Fibonacci number at a given position recursively.
     *
     * @param n the position in the Fibonacci sequence
     * @return the Fibonacci number at position n
     */
    public static int fibonacci(final int n) {
        if (n == 0) {
            return 0;
        } else if (n == 1) {
            return 1;
        } else {
            return fibonacci(n - 1) + fibonacci(n - 2);
        }
    }

    /**
     * Reads integers from the input file and writes
     * their Fibonacci numbers to the output file.
     *
     * @param args command-line arguments
     */
    public static void main(final String[] args) {
        File inputFile = new File(
"/home/vscode/ICS4UC/Unit4/Unit4-03/Unit4-03-Java-Fibonacci/input.txt");
        File outputFile = new File(
"/home/vscode/ICS4UC/Unit4/Unit4-03/Unit4-03-Java-Fibonacci/output.txt");

        try (Scanner scanner = new Scanner(inputFile);
            PrintWriter writer = new PrintWriter(outputFile)) {
            while (scanner.hasNextInt()) {
                int number = scanner.nextInt();
                writer.println(number + ": " + fibonacci(number));
                System.out.println("Wrote to output file.");
            }
        } catch (FileNotFoundException e) {
            System.out.println("Either file does not exist or cannot be read.");
        }
    }
}
